const app = getApp()

Page({
  data: {
    baseUrl: 'http://localhost:8080/reciperecsys/',
    collectionList: [],
    page: 1,
    limit: 10,
    hasMore: true,
    loading: false
  },

  onLoad: function() {
    this.loadCollectionList()
  },

  onShow: function() {
    // 每次显示页面时刷新列表
    this.setData({
      collectionList: [],
      page: 1,
      hasMore: true
    })
    this.loadCollectionList()
  },

  // 加载收藏列表
  loadCollectionList: function() {
    if (this.data.loading || !this.data.hasMore) {
      return
    }

    const token = wx.getStorageSync('token')
    if (!token) {
      wx.showModal({
        title: '提示',
        content: '请先登录',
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

    this.setData({ loading: true })

    wx.request({
      url: this.data.baseUrl + 'customDishCollection/list',
      method: 'GET',
      header: {
        'token': token
      },
      data: {
        page: this.data.page,
        limit: this.data.limit
      },
      success: (res) => {
        console.log('收藏列表返回:', res)
        
        if (res.data && res.data.code === 0) {
          const list = res.data.data.list || []
          const totalCount = res.data.data.totalCount || 0
          
          // 计算每个菜品的性价比
          list.forEach(item => {
            if (item.dishPrice && item.dishPrice > 0) {
              item.costPerformance = (item.dishWeight / item.dishPrice).toFixed(1)
            } else {
              item.costPerformance = '0.0'
            }
          })
          
          this.setData({
            collectionList: this.data.collectionList.concat(list),
            page: this.data.page + 1,
            hasMore: this.data.collectionList.length + list.length < totalCount,
            loading: false
          })
        } else {
          wx.showToast({
            title: res.data.msg || '加载失败',
            icon: 'none'
          })
          this.setData({ loading: false })
        }
      },
      fail: (err) => {
        console.error('加载失败:', err)
        wx.showToast({
          title: '网络错误',
          icon: 'none'
        })
        this.setData({ loading: false })
      }
    })
  },

  // 下拉刷新
  onPullDownRefresh: function() {
    this.setData({
      collectionList: [],
      page: 1,
      hasMore: true
    })
    this.loadCollectionList()
    wx.stopPullDownRefresh()
  },

  // 上拉加载更多
  onReachBottom: function() {
    this.loadCollectionList()
  },

  // 查看详情
  viewDetail: function(e) {
    const dishId = e.currentTarget.dataset.dishid
    wx.navigateTo({
      url: '/pages/customDish/detail?id=' + dishId
    })
  },

  // 取消收藏
  cancelCollect: function(e) {
    const id = e.currentTarget.dataset.id
    const dishName = e.currentTarget.dataset.name
    
    wx.showModal({
      title: '提示',
      content: '确定要取消收藏 "' + dishName + '" 吗？',
      success: (res) => {
        if (res.confirm) {
          this.deleteCollection(id)
        }
      }
    })
  },

  // 去逛逛
  goToBrowse: function() {
    wx.switchTab({
      url: '/pages/customDish/list'
    })
  },

  // 删除收藏记录
  deleteCollection: function(id) {
    const token = wx.getStorageSync('token')
    
    wx.request({
      url: this.data.baseUrl + 'customDishCollection/delete',
      method: 'POST',
      header: {
        'token': token,
        'Content-Type': 'application/json'
      },
      data: [id],
      success: (res) => {
        if (res.data && res.data.code === 0) {
          wx.showToast({
            title: '已取消收藏',
            icon: 'success'
          })
          // 刷新列表
          this.setData({
            collectionList: [],
            page: 1,
            hasMore: true
          })
          this.loadCollectionList()
        } else {
          wx.showToast({
            title: res.data.msg || '操作失败',
            icon: 'none'
          })
        }
      },
      fail: (err) => {
        console.error('删除失败:', err)
        wx.showToast({
          title: '网络错误',
          icon: 'none'
        })
      }
    })
  }
})
