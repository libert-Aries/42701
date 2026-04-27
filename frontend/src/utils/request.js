import axios from 'axios'
import { ElMessage } from 'element-plus'
import { getToken } from './storage'

const request = axios.create({
  baseURL: 'http://localhost:8080',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json;charset=utf-8'
  }
})

request.interceptors.request.use(
  config => {
    const token = getToken()
    if (token) {
      config.headers['Authorization'] = 'Bearer ' + token
    }
    return config
  },
  error => {
    console.error('请求错误:', error)
    return Promise.reject(error)
  }
)

request.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code === 200) {
      return res
    } else {
      const errorMsg = res.message || '请求失败'
      ElMessage.error(errorMsg)
      return Promise.reject(new Error(errorMsg))
    }
  },
  error => {
    console.error('响应错误:', error)
    let errorMsg = '网络错误，请稍后重试'
    if (error.response) {
      const { data, status } = error.response
      if (data && data.message) {
        errorMsg = data.message
      } else if (status === 404) {
        errorMsg = '请求的资源不存在'
      } else if (status === 500) {
        errorMsg = '服务器内部错误'
      }
    } else if (error.message.includes('timeout')) {
      errorMsg = '请求超时，请稍后重试'
    } else if (error.message.includes('Network')) {
      errorMsg = '网络连接失败，请检查网络'
    }
    ElMessage.error(errorMsg)
    return Promise.reject(error)
  }
)

export default request
