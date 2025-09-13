import axios from 'axios'
import { ElNotification, ElMessage } from 'element-plus'
import { getToken } from '@/utils/auth'
axios.defaults.headers['Content-Type'] = 'application/json;charset=utf-8'
export const baseURL = '/api'
const service = axios.create({
  baseURL: baseURL,
})

// request拦截器
service.interceptors.request.use(
  (config) => {
    // 如果存在 token，则在请求头中携带 token
    const token = getToken() // 从你的 auth.js 文件获取 token
    if (token) {
      // 请根据你的后端实际要求设置 Token 的头部名称，常见的是 'Authorization'
      // 例如: config.headers['Authorization'] = 'Bearer ' + token;
      config.headers['Authorization'] = 'Bearer ' + token
    }

    return config
  },
  (error) => {
    // 对请求错误做些什么
    console.error('Request Error:', error)
    return Promise.reject(error)
  },
)

// 响应拦截器
// 响应拦截器
service.interceptors.response.use(
  (response) => {
    // 对响应数据做些什么
    const res = response.data

    // 根据后端返回的 code 进行判断
    // 假设你的后端约定：
    // code: 200 表示成功
    // code: 50008, 50012, 50014 表示登录状态过期，需要重新登录
    // 其他非 200 的 code 表示业务错误
    if (res.code !== 200) {
      // ElMessage.error(res.message || 'Error'); // 如果使用 Element Plus 提示

      // 弹窗提示错误信息
      alert(res.message || 'Error') // 简单的浏览器 alert 提示

      return Promise.reject(new Error(res.message || 'Error'))
    } else {
      return res // 返回实际的业务数据
    }
  },
  (error) => {
    // 对响应错误做些什么
    console.error('Response Error:', error)
    // 常见的 HTTP 状态码处理
    if (error.response) {
      switch (error.response.status) {
        case 400:
          // ElMessage.error('请求错误 (400)');
          alert('请求错误 (400)')
          break
        case 403:
          // ElMessage.error('拒绝访问 (403)');
          alert('拒绝访问 (403)')
          break
        case 404:
          // ElMessage.error(`请求地址出错: ${error.response.config.url} (404)`);
          alert(`请求地址出错: ${error.response.config.url} (404)`)
          break
        case 500:
          // ElMessage.error('服务器内部错误 (500)');
          alert('服务器内部错误 (500)')
          break
        case 502:
          // ElMessage.error('网关错误 (502)');
          alert('网关错误 (502)')
          break
        case 504:
          // ElMessage.error('网关超时 (504)');
          alert('网关超时 (504)')
          break
        default:
          // ElMessage.error(error.message || '未知错误');
          alert(error.message || '未知错误')
      }
    } else {
      // 网络错误或请求被取消
      if (axios.isCancel(error)) {
        console.warn('Request canceled:', error.message)
      } else {
        // ElMessage.error('网络错误或请求超时，请检查网络');
        alert('网络错误或请求超时，请检查网络')
      }
    }
    return Promise.reject(error)
  },
)

export default service
