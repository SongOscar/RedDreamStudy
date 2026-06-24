// 网络请求封装，统一处理 Token、错误提示、加载状态
var config = require('./config.js')
var API = config.API

function request(options) {
  var token = uni.getStorageSync('token')
  var header = { 'Content-Type': 'application/json' }
  if (token) {
    header['Authorization'] = 'Bearer ' + token
  }
  if (options.header) {
    Object.assign(header, options.header)
  }

  return new Promise(function(resolve, reject) {
    uni.request({
      url: options.url,
      method: options.method || 'GET',
      data: options.data || {},
      header: header,
      success: function(res) {
        var data = res.data
        if (res.statusCode === 200) {
          if (data && data.code === 200) {
            resolve(data.data)
          } else if (data && data.code === 401) {
            uni.removeStorageSync('token')
            uni.showToast({ title: '登录已过期，请重新登录', icon: 'none' })
            uni.reLaunch({ url: '/pages/user/login' })
            reject(data)
          } else {
            uni.showToast({ title: (data && data.message) || '请求失败', icon: 'none' })
            reject(data)
          }
        } else {
          uni.showToast({ title: '服务器异常', icon: 'none' })
          reject(res)
        }
      },
      fail: function(err) {
        uni.showToast({ title: '网络错误，请检查网络', icon: 'none' })
        reject(err)
      }
    })
  })
}

// GET 请求
function get(url, data) {
  var query = ''
  if (data) {
    var arr = []
    Object.keys(data).forEach(function(k) {
      if (data[k] !== undefined && data[k] !== null && data[k] !== '') {
        arr.push(encodeURIComponent(k) + '=' + encodeURIComponent(data[k]))
      }
    })
    if (arr.length > 0) query = '?' + arr.join('&')
  }
  return request({ url: url + query, method: 'GET' })
}

// POST 请求
function post(url, data) {
  return request({ url: url, method: 'POST', data: data })
}

// PUT 请求
function put(url, data) {
  return request({ url: url, method: 'PUT', data: data })
}

// DELETE 请求
function del(url, data) {
  return request({ url: url, method: 'DELETE', data: data })
}

// 检查登录状态，未登录则跳转登录页
function requireLogin() {
  var token = uni.getStorageSync('token')
  if (!token) {
    uni.showToast({ title: '请先登录', icon: 'none' })
    uni.navigateTo({ url: '/pages/user/login' })
    return false
  }
  return true
}

module.exports = {
  API: API,
  request: request,
  get: get,
  post: post,
  put: put,
  del: del,
  requireLogin: requireLogin
}
