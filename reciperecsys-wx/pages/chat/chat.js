Page({
  data: {
    messages: [],
    baseUrl: 'http://localhost:8080/reciperecsys/',
    inputText: '',
    currentPage: 1,
    totalPages: 5,
    scrollTop: 0,
    userid: '',
    userAvatar: '../../static/center/face.jpeg',  // 当前用户头像
    loading: false,
    hasMore: true,
    // 菜品识别相关
    showDishResult: false,
    dishImagePath: '',
    dishResults: [],
    dishLoading: false,
    aiAnalysis: ''
  },

  onLoad() {
    // 获取当前登录用户ID和头像
    const userid = wx.getStorageSync("userid");
    this.setData({ userid: userid });
    this.loadUserInfo();
    this.loadMessages(true);
  },

  onShow() {
    // 每次显示页面时更新userid并刷新消息
    const userid = wx.getStorageSync("userid");
    this.setData({ userid: userid });
    this.loadUserInfo();
    this.loadMessages(true);
  },

  // 获取当前用户信息（头像）
  loadUserInfo() {
    const table = wx.getStorageSync("nowTable");
    if (!table || !this.data.userid) return;
    
    wx.request({
      url: `${this.data.baseUrl}${table}/session`,
      method: 'GET',
      header: { 'Token': wx.getStorageSync("token") },
      success: (res) => {
        if (res.data.code === 0 && res.data.data) {
          const userPhoto = res.data.data.usersPhoto;
          if (userPhoto) {
            this.setData({ userAvatar: this.data.baseUrl + userPhoto });
          }
        }
      }
    });
  },

  loadMessages(initialLoad = false) {
    if (this.data.loading) return;
    if (!initialLoad && !this.data.hasMore) return;
    if (!this.data.userid) {
      console.log('userid为空，跳过加载');
      return;
    }
    
    this.setData({ loading: true });

    wx.request({
      url: `${this.data.baseUrl}chat/page2`,
      method: 'GET',
      data: {
        page: initialLoad ? 1 : this.data.currentPage,
        limit: 30,
        userid: this.data.userid
      },
      header: {
        'Token': wx.getStorageSync("token")
      },
      success: res => {
        if (res.statusCode === 200 && res.data.data) {
          const newMessages = res.data.data.list || [];
          const hasMore = newMessages.length > 0 && (initialLoad ? 1 : this.data.currentPage) < this.data.totalPages;
          this.setData({
            messages: initialLoad ? newMessages : [...this.data.messages, ...newMessages],
            loading: false,
            currentPage: initialLoad ? 2 : this.data.currentPage + 1,
            hasMore
          }, () => initialLoad && this.scrollToBottom());
        }
      },
      fail: err => console.error('请求出错', err),
      complete: () => this.setData({ loading: false })
    });
  },

  onInput(e) {
    this.setData({ inputText: e.detail.value });
  },

  sendMessage() {
    const content = this.data.inputText.trim();
    if (!content) return;

    const newMessage = {
      ask: content,
      userid: this.data.userid
    };
    this.setData({ inputText: '' }, () => {
      wx.showLoading({ title: '正在思考...', mask: true });
      wx.request({
        url: `${this.data.baseUrl}chat/save`,
        method: 'POST',
        data: newMessage,
        header: { 'Token': wx.getStorageSync("token") },
        success: res => {
          this.loadMessages(true);
          wx.hideLoading();
        },
        fail: err => {
          console.error('保存失败', err);
          wx.hideLoading();
        }
      });
    });
    this.scrollToBottom();
  },

  scrollToBottom() {
    wx.nextTick(() => {
      wx.createSelectorQuery().select('.chat-list').fields({
        scrollOffset: true,
        size: true
      }).exec(res => {
        if (res[0]) {
          this.setData({ scrollTop: res[0].scrollHeight });
        }
      });
    });
  },

  // 菜品识别 - 选择图片
  chooseImage() {
    wx.showActionSheet({
      itemList: ['拍照', '从相册选择'],
      success: (res) => {
        const sourceType = res.tapIndex === 0 ? ['camera'] : ['album'];
        wx.chooseMedia({
          count: 1,
          mediaType: ['image'],
          sourceType: sourceType,
          camera: 'back',
          success: (result) => {
            const tempFilePath = result.tempFiles[0].tempFilePath;
            this.setData({
              dishImagePath: tempFilePath,
              showDishResult: true,
              dishResults: [],
              aiAnalysis: ''
            });
            this.uploadImage(tempFilePath);
          }
        });
      }
    });
  },

  // 菜品识别 - 上传图片并获取AI分析
  uploadImage(filePath) {
    this.setData({ dishLoading: true, dishResults: [], aiAnalysis: '' });
    
    const userid = wx.getStorageSync("userid");
    console.log('上传图片，userid:', userid);
    
    wx.uploadFile({
      url: `${this.data.baseUrl}file/upload2`,
      filePath: filePath,
      name: 'file',
      formData: {
        'userid': userid
      },
      header: { 'Token': wx.getStorageSync("token") },
      success: (res) => {
        try {
          const data = JSON.parse(res.data);
          console.log('识别结果', data);
          
          if (data.code === 0) {
            // 解析百度识别结果
            if (data.result) {
              const resultData = JSON.parse(data.result);
              const formattedResults = resultData.result.map(item => ({
                ...item,
                probability_percent: (item.probability * 100).toFixed(2)
              }));
              this.setData({ dishResults: formattedResults });
            }
            
            // 设置AI分析结果
            if (data.aiAnalysis) {
              this.setData({ aiAnalysis: data.aiAnalysis });
            }
          } else {
            wx.showToast({ title: '识别失败', icon: 'none' });
          }
        } catch (error) {
          console.error('解析结果失败', error);
          wx.showToast({ title: '解析失败', icon: 'none' });
        }
      },
      fail: (err) => {
        console.error('上传失败', err);
        wx.showToast({ title: '上传失败', icon: 'none' });
      },
      complete: () => {
        this.setData({ dishLoading: false });
      }
    });
  },

  // 关闭菜品识别结果并刷新聊天
  closeDishResult() {
    this.setData({
      showDishResult: false,
      dishImagePath: '',
      dishResults: [],
      aiAnalysis: '',
      // 重置分页状态以便重新加载
      hasMore: true,
      currentPage: 1
    });
    // 刷新聊天记录，显示刚才的识别对话
    setTimeout(() => {
      this.loadMessages(true);
    }, 500);
  },

  // 编辑菜品名称
  editDishName(e) {
    const index = e.currentTarget.dataset.index;
    const currentName = this.data.dishResults[index].name;
    
    wx.showModal({
      title: '修改菜品名称',
      editable: true,
      placeholderText: currentName,
      success: (res) => {
        if (res.confirm && res.content) {
          const newResults = [...this.data.dishResults];
          newResults[index].name = res.content;
          newResults[index].probability_percent = '100.00'; // 手动修改后置信度设为100%
          this.setData({ 
            dishResults: newResults,
            aiAnalysis: '' // 清空AI分析，需要重新分析
          });
          wx.showToast({ title: '已修改，请点击重新分析', icon: 'none' });
        }
      }
    });
  },

  // 手动添加菜品
  addDishManually() {
    wx.showModal({
      title: '添加菜品',
      editable: true,
      placeholderText: '请输入菜品名称',
      success: (res) => {
        if (res.confirm && res.content) {
          const newResults = [...this.data.dishResults];
          newResults.push({
            name: res.content,
            probability: 1,
            probability_percent: '100.00'
          });
          this.setData({ 
            dishResults: newResults,
            aiAnalysis: '' // 清空AI分析，需要重新分析
          });
          wx.showToast({ title: '已添加，请点击重新分析', icon: 'none' });
        }
      }
    });
  },

  // 重新分析（使用修改后的菜品名称）
  reAnalyze() {
    if (this.data.dishResults.length === 0) {
      wx.showToast({ title: '请先添加菜品', icon: 'none' });
      return;
    }

    const dishNames = this.data.dishResults.map(item => item.name).join('、');
    this.setData({ dishLoading: true, aiAnalysis: '' });

    wx.request({
      url: `${this.data.baseUrl}chat/analyzeDish`,
      method: 'POST',
      data: {
        dishNames: dishNames,
        userid: this.data.userid,
        saveRecord: false  // 只分析不保存
      },
      header: { 
        'Token': wx.getStorageSync("token"),
        'Content-Type': 'application/json'
      },
      success: (res) => {
        if (res.data.code === 0) {
          this.setData({ aiAnalysis: res.data.aiAnalysis });
        } else {
          wx.showToast({ title: res.data.msg || '分析失败', icon: 'none' });
        }
      },
      fail: () => {
        wx.showToast({ title: '请求失败', icon: 'none' });
      },
      complete: () => {
        this.setData({ dishLoading: false });
      }
    });
  },

  // 保存到饮食档案
  saveToRecord() {
    if (this.data.dishResults.length === 0) {
      wx.showToast({ title: '请先添加菜品', icon: 'none' });
      return;
    }
    if (!this.data.aiAnalysis) {
      wx.showToast({ title: '请先进行分析', icon: 'none' });
      return;
    }

    const dishNames = this.data.dishResults.map(item => item.name).join('、');
    
    wx.showLoading({ title: '保存中...', mask: true });

    wx.request({
      url: `${this.data.baseUrl}chat/analyzeDish`,
      method: 'POST',
      data: {
        dishNames: dishNames,
        userid: this.data.userid,
        saveRecord: true  // 保存到档案
      },
      header: { 
        'Token': wx.getStorageSync("token"),
        'Content-Type': 'application/json'
      },
      success: (res) => {
        wx.hideLoading();
        if (res.data.code === 0) {
          wx.showToast({ title: '已保存到档案', icon: 'success' });
          // 关闭弹窗并刷新
          setTimeout(() => {
            this.setData({
              showDishResult: false,
              dishImagePath: '',
              dishResults: [],
              aiAnalysis: '',
              hasMore: true,
              currentPage: 1
            });
            this.loadMessages(true);
          }, 1500);
        } else {
          wx.showToast({ title: res.data.msg || '保存失败', icon: 'none' });
        }
      },
      fail: () => {
        wx.hideLoading();
        wx.showToast({ title: '请求失败', icon: 'none' });
      }
    });
  }
});
