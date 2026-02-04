// 调试版本 - 用于排查问题
const app = getApp()

Page({
  data: {
    baseUrl: 'http://localhost:8080/reciperecsys/',
    currentTab: 0,
    swiperList: [],
    todayRecipes: [],
    hotRecipes: [],
    customDishes: [],
    todayDate: '',
    debugInfo: '' // 调试信息
  },

  onLoad: function() {
    console.log('=== 页面开始加载 ===')
    this.addDebugInfo('页面加载开始')
    
    // 测试baseUrl是否正确
    this.addDebugInfo('baseUrl: ' + this.data.baseUrl)
    
    this.loadSwiperData()
    this.loadTodayRecommend()
    this.loadHotRecipes()
    this.loadCustomDishes()
  },

  addDebugInfo: function(info) {
    const time = new Date().toLocaleTimeString()
    const newInfo = `[${time}] ${info}\n`
    this.setData({
      debugInfo: this.data.debugInfo + newInfo
    })
    console.log(newInfo)
  },

  // 加载轮播图数据
  loadSwiperData: function() {
    this.addDebugInfo('开始加载轮播图')
    wx.request({
      url: this.data.baseUrl + 'config/page',
      method: 'GET',
      data: {
        page: 1,
        limit: 5
      },
      success: (res) => {
        this.addDebugInfo('轮播图接口返回: ' + JSON.stringify(res.statusCode))
        console.log('轮播图完整返回:', res)
        
        if (res.data) {
          if (res.data.data && res.data.data.list) {
            const swiperList = res.data.data.list
              .filter(item => item.value)
              .map(item => ({ img: item.value }))
            this.addDebugInfo('轮播图数量: ' + swiperList.length)
            this.setData({ swiperList })
          } else {
            this.addDebugInfo('轮播图数据格式错误')
          }
        }
      },
      fail: (err) => {
        this.addDebugInfo('轮播图加载失败: ' + JSON.stringify(err))
        console.error('轮播图加载失败:', err)
      }
    })
  },

  // 加载今日推荐
  loadTodayRecommend: function() {
    this.addDebugInfo('开始加载今日推荐')
    wx.request({
      url: this.data.baseUrl + 'recipe/list',
      method: 'GET',
      data: {
        page: 1,
        limit: 100
      },
      success: (res) => {
        this.addDebugInfo('今日推荐接口返回: ' + JSON.stringify(res.statusCode))
        console.log('今日推荐完整返回:', res)
        
        if (res.data && res.data.data && res.data.data.list) {
          const allRecipes = res.data.data.list
          this.addDebugInfo('食谱总数: ' + allRecipes.length)
          
          // 按类型分组
          const breakfast = allRecipes.filter(item => item.recipeTypes === 1)
          const lunch = allRecipes.filter(item => item.recipeTypes === 2)
          const dinner = allRecipes.filter(item => item.recipeTypes === 3)
          
          this.addDebugInfo(`早餐:${breakfast.length} 午餐:${lunch.length} 晚餐:${dinner.length}`)
          
          // 随机选择
          const todayRecipes = [
            ...this.getRandomItems(breakfast, 1),
            ...this.getRandomItems(lunch, 1),
            ...this.getRandomItems(dinner, 1)
          ]
          
          this.addDebugInfo('今日推荐数量: ' + todayRecipes.length)
          this.setData({ todayRecipes })
        } else {
          this.addDebugInfo('今日推荐数据格式错误')
        }
      },
      fail: (err) => {
        this.addDebugInfo('今日推荐加载失败: ' + JSON.stringify(err))
        console.error('今日推荐加载失败:', err)
      }
    })
  },

  // 加载热门菜品
  loadHotRecipes: function() {
    this.addDebugInfo('开始加载热门菜品')
    wx.request({
      url: this.data.baseUrl + 'recipe/list',
      method: 'GET',
      data: {
        page: 1,
        limit: 100
      },
      success: (res) => {
        this.addDebugInfo('热门菜品接口返回: ' + JSON.stringify(res.statusCode))
        console.log('热门菜品完整返回:', res)
        
        if (res.data && res.data.data && res.data.data.list) {
          // 按赞数排序
          const sortedList = res.data.data.list.sort((a, b) => {
            return (b.zanNumber || 0) - (a.zanNumber || 0)
          })
          const hotRecipes = sortedList.slice(0, 6)
          this.addDebugInfo('热门菜品数量: ' + hotRecipes.length)
          this.setData({ hotRecipes })
        } else {
          this.addDebugInfo('热门菜品数据格式错误')
        }
      },
      fail: (err) => {
        this.addDebugInfo('热门菜品加载失败: ' + JSON.stringify(err))
        console.error('热门菜品加载失败:', err)
      }
    })
  },

  // 加载自选菜
  loadCustomDishes: function() {
    this.addDebugInfo('开始加载自选菜(使用模拟数据)')
    
    // 使用模拟数据
    const mockData = [
      {
        id: 1,
        dishName: '红烧肉',
        dishPhoto: '/upload/1767771809486.webp',
        dishWeight: 150,
        dishPrice: 12,
        dishCalories: 450
      },
      {
        id: 2,
        dishName: '清炒时蔬',
        dishPhoto: '/upload/1767771828654.webp',
        dishWeight: 200,
        dishPrice: 8,
        dishCalories: 80
      },
      {
        id: 3,
        dishName: '番茄炒蛋',
        dishPhoto: '/upload/1767771841125.webp',
        dishWeight: 180,
        dishPrice: 10,
        dishCalories: 220
      },
      {
        id: 4,
        dishName: '麻婆豆腐',
        dishPhoto: '/upload/1767771852473.jpg',
        dishWeight: 200,
        dishPrice: 10,
        dishCalories: 180
      },
      {
        id: 5,
        dishName: '宫保鸡丁',
        dishPhoto: '/upload/1767771865179.jpg',
        dishWeight: 150,
        dishPrice: 15,
        dishCalories: 320
      },
      {
        id: 6,
        dishName: '蒜蓉西兰花',
        dishPhoto: '/upload/1767771874355.jpg',
        dishWeight: 180,
        dishPrice: 8,
        dishCalories: 90
      }
    ]
    
    this.addDebugInfo('自选菜数量: ' + mockData.length)
    this.setData({ customDishes: mockData })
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
    this.addDebugInfo('切换到Tab: ' + index)
    this.setData({ currentTab: index })
  },

  // 查看详情
  viewDetail: function(e) {
    const id = e.currentTarget.dataset.id
    const type = e.currentTarget.dataset.type
    this.addDebugInfo(`查看详情: type=${type}, id=${id}`)
    
    wx.showToast({
      title: '查看详情功能',
      icon: 'none'
    })
  },

  // 收藏
  collectItem: function(e) {
    const id = e.currentTarget.dataset.id
    const type = e.currentTarget.dataset.type
    this.addDebugInfo(`收藏: type=${type}, id=${id}`)
    
    wx.showToast({
      title: '收藏功能',
      icon: 'none'
    })
  },

  // 显示调试信息
  showDebugInfo: function() {
    wx.showModal({
      title: '调试信息',
      content: this.data.debugInfo,
      showCancel: false
    })
  }
})
