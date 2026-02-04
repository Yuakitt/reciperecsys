const app = getApp()

Page({
  data: {
    baseUrl: 'http://localhost:8080/reciperecsys/',
    dish: {},
    isCollected: false,
    collectionId: null,  // 存储收藏记录的ID
    costPerformance: '0.0'
  },

  onLoad: function(options) {
    console.log('自选菜详情页加载，ID:', options.id)
    if (options.id) {
      this.loadDishDetail(options.id)
      // 检查收藏状态
      this.checkCollectionStatus(options.id)
    }
  },

  // 加载菜品详情
  loadDishDetail: function(id) {
    console.log('=== 开始加载自选菜详情 ===')
    console.log('请求URL:', this.data.baseUrl + 'customDishRecipe/info/' + id)
    
    wx.showLoading({
      title: '加载中...'
    })

    wx.request({
      url: this.data.baseUrl + 'customDishRecipe/info/' + id,
      method: 'GET',
      success: (res) => {
        console.log('详情接口返回:', res)
        wx.hideLoading()
        
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          const dish = res.data.data
          console.log('✅ 成功加载菜品详情:', dish)
          
          // 计算性价比
          const costPerformance = dish.dishPrice > 0 
            ? (dish.dishWeight / dish.dishPrice).toFixed(1) 
            : '0.0'
          
          this.setData({ 
            dish,
            costPerformance
          })
        } else {
          console.error('❌ 接口返回错误:', res.data)
          wx.showToast({
            title: '加载失败',
            icon: 'none'
          })
        }
      },
      fail: (err) => {
        console.error('❌ 接口调用失败:', err)
        wx.hideLoading()
        wx.showToast({
          title: '网络错误',
          icon: 'none'
        })
      }
    })
  },

  // 检查收藏状态
  checkCollectionStatus: function(dishId) {
    const token = wx.getStorageSync('token')
    if (!token) {
      console.log('未登录，无法检查收藏状态')
      return
    }

    console.log('检查收藏状态，dishId:', dishId)

    wx.request({
      url: this.data.baseUrl + 'customDishCollection/list',
      method: 'GET',
      header: {
        'token': token
      },
      data: {
        page: 1,
        limit: 100  // 获取足够多的数据来检查
      },
      success: (res) => {
        console.log('收藏列表返回:', res)
        if (res.data && res.data.code === 0 && res.data.data && res.data.data.list) {
          const list = res.data.data.list
          // 检查当前菜品是否在收藏列表中
          const collectionItem = list.find(item => item.dishId == dishId)
          if (collectionItem) {
            console.log('已收藏，收藏ID:', collectionItem.id)
            this.setData({ 
              isCollected: true,
              collectionId: collectionItem.id
            })
          } else {
            console.log('未收藏')
            this.setData({ 
              isCollected: false,
              collectionId: null
            })
          }
        }
      },
      fail: (err) => {
        console.error('检查收藏状态失败:', err)
      }
    })
  },

  // 切换收藏状态
  toggleCollect: function() {
    const token = wx.getStorageSync('token')
    if (!token) {
      wx.showModal({
        title: '提示',
        content: '收藏功能需要登录，是否前往登录？',
        success: (res) => {
          if (res.confirm) {
            wx.navigateTo({
              url: '/pages/login/login'
            })
          }
        }
      })
      return
    }

    if (this.data.isCollected) {
      // 取消收藏
      this.cancelCollect()
    } else {
      // 添加收藏
      this.addCollect()
    }
  },

  // 添加收藏
  addCollect: function() {
    const token = wx.getStorageSync('token')
    
    wx.request({
      url: this.data.baseUrl + 'customDishCollection/save',
      method: 'POST',
      header: {
        'token': token,
        'Content-Type': 'application/json'
      },
      data: {
        dishId: this.data.dish.id
      },
      success: (res) => {
        console.log('收藏接口返回:', res)
        if (res.data && res.data.code === 0) {
          wx.showToast({
            title: '收藏成功',
            icon: 'success'
          })
          // 重新检查收藏状态，获取收藏ID
          this.checkCollectionStatus(this.data.dish.id)
          // 刷新详情，更新收藏数
          this.loadDishDetail(this.data.dish.id)
        } else if (res.data && res.data.code === 511) {
          // 重复收藏
          wx.showToast({
            title: '菜品已经收藏了',
            icon: 'none',
            duration: 2000
          })
          // 重新检查收藏状态
          this.checkCollectionStatus(this.data.dish.id)
        } else {
          wx.showToast({
            title: res.data.msg || '收藏失败',
            icon: 'none'
          })
        }
      },
      fail: (err) => {
        console.error('收藏失败:', err)
        wx.showToast({
          title: '网络错误',
          icon: 'none'
        })
      }
    })
  },

  // 取消收藏
  cancelCollect: function() {
    const token = wx.getStorageSync('token')
    const collectionId = this.data.collectionId
    
    if (!collectionId) {
      wx.showToast({
        title: '收藏记录不存在',
        icon: 'none'
      })
      return
    }

    wx.showModal({
      title: '提示',
      content: '确定要取消收藏吗？',
      success: (res) => {
        if (res.confirm) {
          wx.request({
            url: this.data.baseUrl + 'customDishCollection/delete',
            method: 'POST',
            header: {
              'token': token,
              'Content-Type': 'application/json'
            },
            data: [collectionId],
            success: (res) => {
              console.log('取消收藏返回:', res)
              if (res.data && res.data.code === 0) {
                this.setData({ 
                  isCollected: false,
                  collectionId: null
                })
                wx.showToast({
                  title: '已取消收藏',
                  icon: 'success'
                })
                // 刷新详情，更新收藏数
                this.loadDishDetail(this.data.dish.id)
              } else {
                wx.showToast({
                  title: res.data.msg || '取消失败',
                  icon: 'none'
                })
              }
            },
            fail: (err) => {
              console.error('取消收藏失败:', err)
              wx.showToast({
                title: '网络错误',
                icon: 'none'
              })
            }
          })
        }
      }
    })
  },

  // 分享菜品
  shareDish: function() {
    wx.showShareMenu({
      withShareTicket: true,
      menus: ['shareAppMessage', 'shareTimeline']
    })
    
    wx.showToast({
      title: '点击右上角分享',
      icon: 'none'
    })
  },

  // 分享给好友
  onShareAppMessage: function() {
    return {
      title: this.data.dish.dishName + ' - 自选菜推荐',
      path: '/pages/customDish/detail?id=' + this.data.dish.id,
      imageUrl: this.data.baseUrl + this.data.dish.dishPhoto
    }
  },

  // 分享到朋友圈
  onShareTimeline: function() {
    return {
      title: this.data.dish.dishName + ' - 自选菜推荐',
      query: 'id=' + this.data.dish.id,
      imageUrl: this.data.baseUrl + this.data.dish.dishPhoto
    }
  }
})
