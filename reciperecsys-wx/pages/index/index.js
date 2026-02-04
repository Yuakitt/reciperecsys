const app = getApp()

Page({
  data: {
    baseUrl: 'http://localhost:8080/reciperecsys/', // 根据实际情况修改
    currentTab: 0, // 当前选中的Tab: 0-今日推荐, 1-热门菜品, 2-营养搭配
    swiperList: [], // 轮播图数据
    todayRecipes: [], // 今日推荐(健康食谱-早中晚餐随机)
    hotRecipes: [], // 热门菜品(根据收藏量、点击量排序)
    customDishes: [], // 营养搭配(自选菜食谱)
    forumList: [], // 论坛列表
    todayDate: '', // 今天的日期,用于判断是否需要刷新今日推荐
  },

  onLoad: function() {
    console.log('=== 页面开始加载 ===')
    console.log('baseUrl:', this.data.baseUrl)
    
    // 直接从后端加载真实数据
    this.loadSwiperData()
    this.loadTodayRecommend()
    this.loadHotRecipes()
    this.loadCustomDishes()
    this.loadForumList()
  },

  onShow: function() {
    // 检查是否需要刷新今日推荐
    const today = this.getTodayDate()
    if (this.data.todayDate !== today) {
      this.setData({ todayDate: today })
      this.loadTodayRecommend()
    }
  },

  // 获取今天的日期字符串
  getTodayDate: function() {
    const date = new Date()
    return `${date.getFullYear()}-${date.getMonth() + 1}-${date.getDate()}`
  },

  // 加载轮播图数据
  loadSwiperData: function() {
    console.log('开始加载轮播图')
    wx.request({
      url: this.data.baseUrl + 'config/page',
      method: 'GET',
      data: {
        page: 1,
        limit: 5
      },
      success: (res) => {
        console.log('轮播图接口返回:', res)
        if (res.data && res.data.data && res.data.data.list) {
          const swiperList = res.data.data.list
            .filter(item => item.value)
            .map(item => ({ img: item.value }))
          console.log('轮播图数据:', swiperList)
          this.setData({ swiperList })
        }
      },
      fail: (err) => {
        console.error('加载轮播图失败:', err)
      }
    })
  },

  // 加载今日推荐(健康食谱-早中晚餐随机)
  loadTodayRecommend: function() {
    console.log('=== 开始加载今日推荐 ===')
    console.log('请求URL:', this.data.baseUrl + 'recipe/list')
    
    wx.request({
      url: this.data.baseUrl + 'recipe/list',
      method: 'GET',
      data: {
        page: 1,
        limit: 100
      },
      success: (res) => {
        console.log('=== 今日推荐接口返回 ===')
        console.log('状态码:', res.statusCode)
        console.log('返回数据:', res.data)
        
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          if (res.data.data && res.data.data.list && res.data.data.list.length > 0) {
            const allRecipes = res.data.data.list
            
            // 按类型分组
            const breakfast = allRecipes.filter(item => item.recipeTypes === 1) // 早餐
            const lunch = allRecipes.filter(item => item.recipeTypes === 2) // 午餐
            const dinner = allRecipes.filter(item => item.recipeTypes === 3) // 晚餐
            
            console.log('早餐数量:', breakfast.length, '午餐数量:', lunch.length, '晚餐数量:', dinner.length)
            
            // 随机选择
            const todayRecipes = [
              ...this.getRandomItems(breakfast, 1),
              ...this.getRandomItems(lunch, 1),
              ...this.getRandomItems(dinner, 1)
            ]
            
            console.log('✅ 成功加载今日推荐，共', todayRecipes.length, '条')
            console.log('今日推荐数据:', todayRecipes)
            this.setData({ todayRecipes })
          } else {
            console.warn('⚠️ 今日推荐接口返回成功但数据为空')
            wx.showToast({
              title: '暂无今日推荐数据',
              icon: 'none'
            })
          }
        } else {
          console.error('❌ 今日推荐接口返回错误:', res.data)
          wx.showToast({
            title: '加载今日推荐失败',
            icon: 'none'
          })
        }
      },
      fail: (err) => {
        console.error('❌ 今日推荐接口调用失败:', err)
        console.error('错误详情:', JSON.stringify(err))
        wx.showToast({
          title: '网络错误，请检查后端服务',
          icon: 'none'
        })
      }
    })
  },

  // 加载热门菜品(根据收藏量、点击量排序)
  loadHotRecipes: function() {
    console.log('=== 开始加载热门菜品 ===')
    console.log('请求URL:', this.data.baseUrl + 'recipe/list')
    
    wx.request({
      url: this.data.baseUrl + 'recipe/list',
      method: 'GET',
      data: {
        page: 1,
        limit: 100
      },
      success: (res) => {
        console.log('=== 热门菜品接口返回 ===')
        console.log('状态码:', res.statusCode)
        console.log('返回数据:', res.data)
        
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          if (res.data.data && res.data.data.list && res.data.data.list.length > 0) {
            // 按赞数排序
            const sortedList = res.data.data.list.sort((a, b) => {
              return (b.zanNumber || 0) - (a.zanNumber || 0)
            })
            // 取前6个热门菜品
            const hotRecipes = sortedList.slice(0, 6)
            console.log('✅ 成功加载热门菜品，共', hotRecipes.length, '条')
            console.log('热门菜品数据:', hotRecipes)
            this.setData({ hotRecipes })
          } else {
            console.warn('⚠️ 热门菜品接口返回成功但数据为空')
            wx.showToast({
              title: '暂无热门菜品数据',
              icon: 'none'
            })
          }
        } else {
          console.error('❌ 热门菜品接口返回错误:', res.data)
          wx.showToast({
            title: '加载热门菜品失败',
            icon: 'none'
          })
        }
      },
      fail: (err) => {
        console.error('❌ 热门菜品接口调用失败:', err)
        console.error('错误详情:', JSON.stringify(err))
        wx.showToast({
          title: '网络错误，请检查后端服务',
          icon: 'none'
        })
      }
    })
  },

  // 加载自选菜食谱
  loadCustomDishes: function() {
    console.log('=== 开始加载自选菜（营养搭配） ===')
    console.log('请求URL:', this.data.baseUrl + 'customDishRecipe/list')
    
    // 从后端接口加载真实数据
    wx.request({
      url: this.data.baseUrl + 'customDishRecipe/list',
      method: 'GET',
      data: {
        page: 1,
        limit: 100,
        sort: 'collection_number', // 按收藏量排序
        order: 'desc'
      },
      success: (res) => {
        console.log('=== 自选菜接口返回 ===')
        console.log('状态码:', res.statusCode)
        console.log('返回数据:', res.data)
        
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          if (res.data.data && res.data.data.list && res.data.data.list.length > 0) {
            const customDishes = res.data.data.list.slice(0, 6)
            console.log('✅ 成功加载自选菜数据，共', customDishes.length, '条')
            console.log('第一条数据:', customDishes[0])
            this.setData({ customDishes })
          } else {
            console.warn('⚠️ 接口返回成功但数据为空')
            wx.showToast({
              title: '暂无自选菜数据',
              icon: 'none'
            })
          }
        } else {
          console.error('❌ 接口返回错误:', res.data)
          wx.showToast({
            title: '加载自选菜失败',
            icon: 'none'
          })
        }
      },
      fail: (err) => {
        console.error('❌ 自选菜接口调用失败:', err)
        console.error('错误详情:', JSON.stringify(err))
        wx.showToast({
          title: '网络错误，请检查后端服务',
          icon: 'none'
        })
      }
    })
  },

  // 随机获取指定数量的元素
  getRandomItems: function(array, count) {
    if (!array || array.length === 0) return []
    const shuffled = array.sort(() => 0.5 - Math.random())
    return shuffled.slice(0, count)
  },

  // 切换Tab
  switchTab: function(e) {
    const index = parseInt(e.currentTarget.dataset.index)
    this.setData({ currentTab: index })
  },

  // 查看详情
  viewDetail: function(e) {
    const id = e.currentTarget.dataset.id
    const type = e.currentTarget.dataset.type
    
    console.log('查看详情 - ID:', id, 'Type:', type)
    
    if (type === 'recipe') {
      wx.navigateTo({
        url: `/pages/recipe/detail?id=${id}`,
        fail: (err) => {
          console.error('跳转失败:', err)
          wx.showToast({
            title: '页面跳转失败',
            icon: 'none'
          })
        }
      })
    } else if (type === 'custom') {
      // 跳转到自选菜详情页
      wx.navigateTo({
        url: `/pages/customDish/detail?id=${id}`,
        fail: (err) => {
          console.error('跳转失败:', err)
          wx.showToast({
            title: '页面跳转失败',
            icon: 'none'
          })
        }
      })
    }
  },

  // 收藏/取消收藏
  collectItem: function(e) {
    const id = e.currentTarget.dataset.id
    const type = e.currentTarget.dataset.type
    
    console.log('收藏 - ID:', id, 'Type:', type)
    
    // 检查是否登录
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

    // 调用收藏接口
    const url = type === 'recipe' 
      ? this.data.baseUrl + 'recipeCollection/save'
      : this.data.baseUrl + 'customDishCollection/save'
    
    console.log('收藏接口URL:', url)
    
    wx.request({
      url: url,
      method: 'POST',
      header: {
        'token': token,
        'Content-Type': 'application/json'
      },
      data: {
        recipeId: type === 'recipe' ? id : undefined,
        dishId: type === 'custom' ? id : undefined,
        recipeCollectionTypes: 1 // 1-收藏
      },
      success: (res) => {
        console.log('收藏接口返回:', res)
        console.log('返回数据详情:', res.data)
        
        if (res.data && res.data.code === 0) {
          wx.showToast({
            title: '收藏成功',
            icon: 'success'
          })
          // 刷新数据
          if (this.data.currentTab === 0) {
            this.loadTodayRecommend()
          } else if (this.data.currentTab === 1) {
            this.loadHotRecipes()
          } else {
            this.loadCustomDishes()
          }
        } else if (res.data && res.data.code === 511) {
          // 511表示重复收藏
          wx.showToast({
            title: '菜品已经收藏了',
            icon: 'none',
            duration: 2000
          })
        } else {
          // 其他错误
          const msg = res.data.msg || '操作失败'
          wx.showToast({
            title: msg,
            icon: 'none'
          })
        }
      },
      fail: (err) => {
        console.error('收藏接口调用失败:', err)
        wx.showToast({
          title: '网络错误',
          icon: 'none'
        })
      }
    })
  },

  // 加载论坛列表
  loadForumList: function() {
    console.log('=== 开始加载论坛列表 ===')
    
    wx.request({
      url: this.data.baseUrl + 'forum/list',
      method: 'GET',
      data: {
        page: 1,
        limit: 3, // 只显示最新3条
        sort: 'create_time',
        order: 'desc'
      },
      success: (res) => {
        console.log('论坛接口返回:', res)
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          if (res.data.data && res.data.data.list) {
            const forumList = res.data.data.list.map(item => {
              // 截取内容，最多显示50个字符
              if (item.forumContent && item.forumContent.length > 50) {
                item.forumContent = item.forumContent.substring(0, 50) + '...'
              }
              return item
            })
            console.log('✅ 成功加载论坛数据，共', forumList.length, '条')
            this.setData({ forumList })
          }
        }
      },
      fail: (err) => {
        console.error('❌ 论坛接口调用失败:', err)
      }
    })
  },

  // 跳转到论坛页面
  goToForum: function() {
    wx.navigateTo({
      url: '/pages/forum/forum-index'
    })
  },

  // 查看论坛详情
  viewForumDetail: function(e) {
    const id = e.currentTarget.dataset.id
    wx.navigateTo({
      url: '/pages/forum/forum-detail?id=' + id
    })
  }

})
