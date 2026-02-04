import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
    // 解决多次点击左侧菜单报错问题
    const VueRouterPush = VueRouter.prototype.push
    VueRouter.prototype.push = function push (to) {
    return VueRouterPush.call(this, to).catch(err => err)
    }
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
import beifen from '@/views/modules/databaseBackup/beifen'
import huanyuan from '@/views/modules/databaseBackup/huanyuan'

     import admin from '@/views/modules/admin/list'
     import logs from '@/views/modules/logs/list'
    import dictionary from '@/views/modules/dictionary/list'
    import forum from '@/views/modules/forum/list'
    import usershealthdata from '@/views/modules/usershealthdata/list'
    import healthtips from '@/views/modules/healthtips/list'
    import dailyplan from '@/views/modules/dailyplan/list'
    import recipe from '@/views/modules/recipe/list'
    import recipeCollection from '@/views/modules/recipeCollection/list'
    import recipeComment from '@/views/modules/recipeComment/list'
    import customDishRecipe from '@/views/modules/customDishRecipe/list'
    import news from '@/views/modules/news/list'
    import medicine from '@/views/modules/medicine/list'
    import users from '@/views/modules/users/list'
    import sports from '@/views/modules/sports/list'
    import sportsCollection from '@/views/modules/sportsCollection/list'
    import sportsComment from '@/views/modules/sportsComment/list'
    import config from '@/views/modules/config/list'
    import dictionaryForumState from '@/views/modules/dictionaryForumState/list'
    import dictionaryHealthtips from '@/views/modules/dictionaryHealthtips/list'
    import dictionaryRecipe from '@/views/modules/dictionaryRecipe/list'
    import dictionaryRecipeCollection from '@/views/modules/dictionaryRecipeCollection/list'
    import dictionaryNews from '@/views/modules/dictionaryNews/list'
    import dictionarySex from '@/views/modules/dictionarySex/list'
    import dictionaryShenti from '@/views/modules/dictionaryShenti/list'
    import dictionaryMedicine from '@/views/modules/dictionaryMedicine/list'
    import dictionarySports from '@/views/modules/dictionarySports/list'
    import dictionarySportsCollection from '@/views/modules/dictionarySportsCollection/list'





//2.配置路由   注意：名字
const routes = [{
    path: '/index',
    name: '首页',
    component: Index,
    children: [{
      // 这里不设置值，是把main作为默认页面
      path: '/',
      name: '首页',
      component: Home,
      meta: {icon:'', title:'center'}
    }, {
      path: '/updatePassword',
      name: '修改密码',
      component: UpdatePassword,
      meta: {icon:'', title:'updatePassword'}
    }, {
      path: '/pay',
      name: '支付',
      component: pay,
      meta: {icon:'', title:'pay'}
    }, {
      path: '/center',
      name: '个人信息',
      component: center,
      meta: {icon:'', title:'center'}
    }, {
        path: '/huanyuan',
        name: '数据还原',
        component: huanyuan
    }, {
        path: '/beifen',
        name: '数据备份',
        component: beifen
    }, {
        path: '/admin',
        name: '管理信息',
        component: admin
    }, {
      path: '/logs',
      name: '日志管理',
      component: logs
  }
    ,{
        path: '/dictionaryForumState',
        name: '帖子状态',
        component: dictionaryForumState
    }
    ,{
        path: '/dictionaryHealthtips',
        name: '贴士类型',
        component: dictionaryHealthtips
    }
    ,{
        path: '/dictionaryRecipe',
        name: '饮食类型',
        component: dictionaryRecipe
    }
    ,{
        path: '/dictionaryRecipeCollection',
        name: '收藏表类型',
        component: dictionaryRecipeCollection
    }
    ,{
        path: '/dictionaryNews',
        name: '公告类型',
        component: dictionaryNews
    }
    ,{
        path: '/dictionarySex',
        name: '性别',
        component: dictionarySex
    }
    ,{
        path: '/dictionaryShenti',
        name: '身体状况',
        component: dictionaryShenti
    }
    ,{
        path: '/dictionaryMedicine',
        name: '药品类型',
        component: dictionaryMedicine
    }
    ,{
        path: '/dictionarySports',
        name: '运动类型',
        component: dictionarySports
    }
    ,{
        path: '/dictionarySportsCollection',
        name: '收藏表类型',
        component: dictionarySportsCollection
    }
    ,{
        path: '/config',
        name: '轮播图',
        component: config
    }


    ,{
        path: '/dictionary',
        name: '字典',
        component: dictionary
      }
    ,{
        path: '/forum',
        name: '论坛',
        component: forum
      }
    ,{
        path: '/usershealthdata',
        name: '用户档案',
        component: usershealthdata
      }
    ,{
        path: '/healthtips',
        name: '健康贴士',
        component: healthtips
      }
    ,{
        path: '/dailyplan',
        name: '记录饮食',
        component: dailyplan
      }
    ,{
        path: '/recipe',
        name: '健康食谱',
        component: recipe
      }
    ,{
        path: '/recipeCollection',
        name: '健康食谱收藏',
        component: recipeCollection
      }
    ,{
        path: '/recipeComment',
        name: '健康食谱留言',
        component: recipeComment
      }
    ,{
        path: '/customDishRecipe',
        name: '自选菜管理',
        component: customDishRecipe
      }
    ,{
        path: '/news',
        name: '公告信息',
        component: news
      }
    ,{
        path: '/medicine',
        name: '药品信息',
        component: medicine
      }
    ,{
        path: '/users',
        name: '用户',
        component: users
      }
    ,{
        path: '/sports',
        name: '运动教程',
        component: sports
      }
    ,{
        path: '/sportsCollection',
        name: '运动教程收藏',
        component: sportsCollection
      }
    ,{
        path: '/sportsComment',
        name: '运动教程留言',
        component: sportsComment
      }


    ]
  },
  {
    path: '/login',
    name: 'login',
    component: Login,
    meta: {icon:'', title:'login'}
  },
  {
    path: '/register',
    name: 'register',
    component: register,
    meta: {icon:'', title:'register'}
  },
  {
    path: '/',
    name: '首页',
    redirect: '/index'
  }, /*默认跳转路由*/
  {
    path: '*',
    component: NotFound
  }
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
  mode: 'hash',
  /*hash模式改为history*/
  routes // （缩写）相当于 routes: routes
})

export default router;
