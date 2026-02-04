// 简化测试版本 - 用于排查问题
const app = getApp()

Page({
  data: {
    baseUrl: 'http://localhost:8080/reciperecsys/',
    currentTab: 0,
    swiperList: [],
    todayRecipes: [],
    hotRecipes: [],
    customDishes: [],
    forumList: [],
    todayDate: '',
    
    // 调试信息
    debugInfo: {
      swiperLoaded: false,
      todayLoaded: false,
      hotLoaded: false,
      customLoaded: false,
      forumLoaded: false
    }
  },

  onLoad: function() {
    console.log('========================================')
    console.log('🚀 页面开始加载')
    console.log('baseUrl:', this.data.baseUrl)
    console.log('========================================')
    
    // 先测试一个简单的数据绑定
    this.setData({
      todayRecipes: [
        {id: 999, recipeName: '🧪 测试数据', recipeNum: 500, recipeTypes: 1, recipePhoto: 'test.jpg'}
      ]
    })
    console.log('✅ 测试数据已设置，todayRecipes.length =', this.data.todayRecipes.length)
    
    // 延迟1秒后加载真实数据
    setTimeout(() => {
      console.log('开始加载真实数据...')
      this.loadAllData()
    }, 1000)
  },

  loadAllData: function() {
    console.log('📡 开始加载所有数据...')
    
    // 1. 加载轮播图
    this.loadSwiperData()
    
    // 2. 加载今日推荐
    this.loadTodayRecommend()
    
    // 3. 加载热门菜品
    this.loadHotRecipes()
    
    // 4. 加载自选菜（可能会401）
    this.loadCustomDishes()
    
    // 5. 加载论坛
    this.loadForumList()
  },

  // 加载轮播图
  loadSwiperData: function() {
    console.log('📸 [1/5] 开始加载轮播图...')
    wx.request({
      url: this.data.baseUrl + 'config/page',
      method: 'GET',
      data: { page: 1, limit: 5 },
      success: (res) => {
        console.log('轮播图响应:', res)
        if (res.data && res.data.data && res.data.data.list) {
          const swiperList = res.data.data.list
            .filter(item => item.value)
            .map(item => ({ img: item.value }))
          this.setData({ 
            swiperList,
            'debugInfo.swiperLoaded': true
          })
          console.log('✅ 轮播图加载成功，共', swiperList.length, '张')
        }
      },
      fail: (err) => {
        console.error('❌ 轮播图加载失败:', err)
      }
    })
  },

  // 加载今日推荐
  loadTodayRecommend: function() {
    console.log('🍽️ [2/5] 开始加载今日推荐...')
    wx.request({
      url: this.data.baseUrl + 'recipe/list',
      method: 'GET',
      data: { page: 1, limit: 100 },
      success: (res) => {
        console.log('今日推荐响应:', res)
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          if (res.data.data && res.data.data.list && res.data.data.list.length > 0) {
            const allRecipes = res.data.data.list
            const breakfast = allRecipes.filter(item => item.recipeTypes === 1)
            const lunch = allRecipes.filter(item => item.recipeTypes === 2)
            const dinner = allRecipes.filter(item => item.recipeTypes === 3)
            
            const todayRecipes = [
              ...this.getRandomItems(breakfast, 1),
              ...this.getRandomItems(lunch, 1),
              ...this.getRandomItems(dinner, 1)
            ]
            
            this.setData({ 
              todayRecipes,
              'debugInfo.todayLoaded': true
            })
            console.log('✅ 今日推荐加载成功，共', todayRecipes.length, '条')
            console.log('今日推荐数据:', todayRecipes)
          } else {
            console.warn('⚠️ 今日推荐数据为空')
          }
        } else {
          console.error('❌ 今日推荐接口返回错误:', res.data)
        }
      },
      fail: (err) => {
        console.error('❌ 今日推荐请求失败:', err)
      }
    })
  },

  // 加载热门菜品
  loadHotRecipes: function() {
    console.log('🔥 [3/5] 开始加载热门菜品...')
    wx.request({
      url: this.data.baseUrl + 'recipe/list',
      method: 'GET',
      data: { page: 1, limit: 100 },
      success: (res) => {
        console.log('热门菜品响应:', res)
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          if (res.data.data && res.data.data.list && res.data.data.list.length > 0) {
            const sortedList = res.data.data.list.sort((a, b) => {
              return (b.zanNumber || 0) - (a.zanNumber || 0)
            })
            const hotRecipes = sortedList.slice(0, 6)
            this.setData({ 
              hotRecipes,
              'debugInfo.hotLoaded': true
            })
            console.log('✅ 热门菜品加载成功，共', hotRecipes.length, '条')
          } else {
            console.warn('⚠️ 热门菜品数据为空')
          }
        } else {
          console.error('❌ 热门菜品接口返回错误:', res.data)
        }
      },
      fail: (err) => {
        console.error('❌ 热门菜品请求失败:', err)
      }
    })
  },

  // 加载自选菜
  loadCustomDishes: function() {
    console.log('🥗 [4/5] 开始加载自选菜...')
    wx.request({
      url: this.data.baseUrl + 'customDishRecipe/list',
      method: 'GET',
      data: { page: 1, limit: 100 },
      success: (res) => {
        console.log('自选菜响应:', res)
        if (res.statusCode === 200 && res.data) {
          if (res.data.code === 0 && res.data.data && res.data.data.list) {
            const customDishes = res.data.data.list.slice(0, 6)
            this.setData({ 
              customDishes,
              'debugInfo.customLoaded': true
            })
            console.log('✅ 自选菜加载成功，共', customDishes.length, '条')
          } else if (res.data.code === 401) {
            console.warn('⚠️ 自选菜接口需要登录(401)，跳过')
            // 不影响其他数据的显示
          } else {
            console.error('❌ 自选菜接口返回错误:', res.data)
          }
        }
      },
      fail: (err) => {
        console.error('❌ 自选菜请求失败:', err)
      }
    })
  },

  // 加载论坛
  loadForumList: function() {
    console.log('💬 [5/5] 开始加载论坛...')
    wx.request({
      url: this.data.baseUrl + 'forum/list',
      method: 'GET',
      data: { page: 1, limit: 3 },
      success: (res) => {
        console.log('论坛响应:', res)
        if (res.statusCode === 200 && res.data && res.data.code === 0) {
          if (res.data.data && res.data.data.list) {
            const forumList = res.data.data.list
            this.setData({ 
              forumList,
              'debugInfo.forumLoaded': true
            })
            console.log('✅ 论坛加载成功，共', forumList.length, '条')
          }
        }
        
        // 打印最终状态
        console.log('========================================')
        console.log('📊 数据加载完成统计:')
        console.log('轮播图:', this.data.debugInfo.swiperLoaded ? '✅' : '❌')
        console.log('今日推荐:', this.data.debugInfo.todayLoaded ? '✅' : '❌', '(', this.data.todayRecipes.length, '条)')
        console.log('热门菜品:', this.data.debugInfo.hotLoaded ? '✅' : '❌', '(', this.data.hotRecipes.length, '条)')
        console.log('自选菜:', this.data.debugInfo.customLoaded ? '✅' : '❌', '(', this.data.customDishes.length, '条)')
        console.log('论坛:', this.data.debugInfo.forumLoaded ? '✅' : '❌', '(', this.data.forumList.length, '条)')
        console.log('========================================')
      },
      fail: (err) => {
        console.error('❌ 论坛请求失败:', err)
      }
    })
  },

  // 随机获取元素
  getRandomItems: function(array, count) {
    if (!array || array.length === 0) return []
    const shuffled = array.sort(() => 0.5 - Math.random())
    return shuffled.slice(0, count)
  },

  // 切换Tab
  switchTab: function(e) {
    const index = parseInt(e.currentTarget.dataset.index)
    console.log('切换Tab到:', index)
    this.setData({ currentTab: index })
  },

  // 查看详情
  viewDetail: function(e) {
    const id = e.currentTarget.dataset.id
    const type = e.currentTarget.dataset.type
    console.log('查看详情 - ID:', id, 'Type:', type)
    
    if (type === 'recipe') {
      wx.navigateTo({
        url: `/pages/recipe/detail?id=${id}`
      })
    } else if (type === 'custom') {
      wx.navigateTo({
        url: `/pages/customDish/detail?id=${id}`
      })
    }
  },

  // 收藏
  collectItem: function(e) {
    console.log('收藏功能暂未实现')
    wx.showToast({
      title: '收藏功能开发中',
      icon: 'none'
    })
  },

  // 跳转论坛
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
