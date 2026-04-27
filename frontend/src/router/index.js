import { createRouter, createWebHistory } from 'vue-router'
import { getToken } from '../utils/storage'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue'),
    meta: {
      title: '首页',
      requiresAuth: true
    }
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue'),
    meta: {
      title: '登录',
      requiresAuth: false
    }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue'),
    meta: {
      title: '注册',
      requiresAuth: false
    }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  console.log('路由守卫: to=', to.path, 'from=', from.path)
  document.title = to.meta.title || '实验室管理系统'
  
  const token = getToken()
  console.log('当前token:', token ? '存在' : '不存在')
  
  if (to.meta.requiresAuth) {
    if (token) {
      console.log('已登录，允许访问:', to.path)
      next()
    } else {
      console.log('未登录，重定向到登录页')
      next('/login')
    }
  } else {
    if (token && (to.path === '/login' || to.path === '/register')) {
      console.log('已登录，访问登录/注册页，重定向到首页')
      next('/')
    } else {
      console.log('允许访问:', to.path)
      next()
    }
  }
})

export default router
