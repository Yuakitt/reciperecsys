const app = getApp()

Page({
  data: {
    baseUrl: 'http://localhost:8080/reciperecsys/',
    dishList: [],
    searchKeyword: '',
    currentCategory: '',
    page: 1,
    limit: 10,
    hasMore: true,
    loading: false,
    showFilter: false,
    priceRange: '',
    calorieRange: ''
  },

  onLoad: function() {
    this.loadDishList()
  },

  onPullDownRefresh: function() {
    this.setData({
      page: 1,
      dishList: [],
      hasMore: true
    })
    this.loadDishList()
  },

  onReachBottom: function() {
    if (this.data.hasMore && !this.data.loading) {
      this.setData({
        page: this.data.page + 1
      })
      this.loadDishList()
    }
  },

  // 加载菜品列表
  loadDishList: function() {
    if (this.data.loading) return
    
    this.setData({ loading: true })
    console.log('=== 开始加载自选菜列表 ===')
    
    const params = {
      page: this.data.page,
      limit: this.data.limit,
      sort: 'collection_number',
      order: 'desc'
    }

    // 添加搜索关键词
    if (this.data.searchKeyword) {
      params.dishName = this.data.searchKeyword
    }

    // 添加分类筛选
    if (this.data.currentCategory === 'hot') {
      params.sort = 'collection_number'
    } else if (this.data.currentCategory === 'new') {
      params.sort = 'create_time'
    } else if (this.data.currentCategory === 'lowcal') {
      params.dishCaloriesEnd = 300
    } else if (this.data.currentCategory === 'cheap') {
      params.dishPriceEnd = 5
    }

    // 添加价格筛选
    if (this.data.priceRange) {
      const [min, max] = this.data.priceRange.split('-')
      if (min) params.dishPriceStart = min
      if (max) params.dishPriceEnd = max
    }

    // 添加热量筛选
    if (this.data.calorieRange) {
      const [min, max] = this.data.calorieRange.split('-')
      if (min) params.dishCaloriesStart = min
      if (max) params.dishCaloriesEnd = max
    }

    console.log('请求参数:', params)

    wx.request({
      url: this.data.baseUrl + 'customDishRecipe/list',
      method: 'GET',
      data: params,
      success: (res) => {
        console.log('列表接口返回:', res)
        wx.stopPullDownRefresh()
        this.setData({ loading: false })
        
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          const newList = res.data.data.list || []
          console.log('✅ 成功加载', newList.length, '条数据')
          
          const dishList = this.data.page === 1 ? newList : [...this.data.dishList, ...newList]
          const hasMore = newList.length >= this.data.limit
          
          this.setData({
            dishList,
            hasMore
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
        wx.stopPullDownRefresh()
        this.setData({ loading: false })
        wx.showToast({
          title: '网络错误',
          icon: 'none'
        })
      }
    })
  },

  // 搜索输入
  onSearchInput: function(e) {
    this.setData({
      searchKeyword: e.detail.value
    })
    // 防抖处理
    clearTimeout(this.searchTimer)
    this.searchTimer = setTimeout(() => {
      this.setData({
        page: 1,
        dishList: []
      })
      this.loadDishList()
    }, 500)
  },

  // 选择分类
  selectCategory: function(e) {
    const category = e.currentTarget.dataset.category
    this.setData({
      currentCategory: category,
      page: 1,
      dishList: []
    })
    this.loadDishList()
  },

  // 查看详情
  viewDetail: function(e) {
    const id = e.currentTarget.dataset.id
    wx.navigateTo({
      url: '/pages/customDish/detail?id=' + id
    })
  },

  // 收藏菜品
  collectDish: function(e) {
    const id = e.currentTarget.dataset.id
    const index = e.currentTarget.dataset.index
    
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

    wx.request({
      url: this.data.baseUrl + 'customDishCollection/save',
      method: 'POST',
      header: {
        'token': token,
        'Content-Type': 'application/json'
      },
      data: {
        dishId: id
      },
      success: (res) => {
        console.log('收藏接口返回:', res)
        if (res.data && res.data.code === 0) {
          wx.showToast({
            title: '收藏成功',
            icon: 'success'
          })
          // 更新列表中的收藏状态
          const dishList = this.data.dishList
          dishList[index].isCollected = true
          dishList[index].collectionNumber = (dishList[index].collectionNumber || 0) + 1
          this.setData({ dishList })
        } else if (res.data && res.data.code === 511) {
          // 511表示重复收藏
          wx.showToast({
            title: '菜品已经收藏了',
            icon: 'none',
            duration: 2000
          })
        } else {
          wx.showToast({
            title: res.data.msg || '收藏失败',
            icon: 'none'
          })
        }
      }
    })
  },

  // 显示筛选弹窗
  showFilterModal: function() {
    this.setData({ showFilter: true })
  },

  // 隐藏筛选弹窗
  hideFilterModal: function() {
    this.setData({ showFilter: false })
  },

  // 阻止冒泡
  stopPropagation: function() {},

  // 选择价格范围
  selectPriceRange: function(e) {
    this.setData({
      priceRange: e.currentTarget.dataset.range
    })
  },

  // 选择热量范围
  selectCalorieRange: function(e) {
    this.setData({
      calorieRange: e.currentTarget.dataset.range
    })
  },

  // 重置筛选
  resetFilter: function() {
    this.setData({
      priceRange: '',
      calorieRange: ''
    })
  },

  // 应用筛选
  applyFilter: function() {
    this.setData({
      showFilter: false,
      page: 1,
      dishList: []
    })
    this.loadDishList()
  }
})
