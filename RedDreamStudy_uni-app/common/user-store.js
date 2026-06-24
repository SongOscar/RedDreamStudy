/**
 * 用户状态管理工具
 * 提供跨组件登录状态读取、用户信息缓存与清除
 * 注意：uni-app 的 uni.getStorageSync 不是响应式的，
 * 各组件应在 onShow 中调用 refresh() 以同步最新状态。
 */
var STORAGE_KEYS = {
  token: 'token',
  userId: 'userId',
  username: 'username',
  nickname: 'nickname',
  role: 'role'
}

/**
 * 检查是否已登录（token 存在）
 */
function isLogin() {
  return !!uni.getStorageSync(STORAGE_KEYS.token)
}

/**
 * 从 storage 读取缓存的用户信息
 */
function getCachedUser() {
  if (!isLogin()) return null
  return {
    userId: uni.getStorageSync(STORAGE_KEYS.userId) || null,
    username: uni.getStorageSync(STORAGE_KEYS.username) || '',
    nickname: uni.getStorageSync(STORAGE_KEYS.nickname) || '',
    role: uni.getStorageSync(STORAGE_KEYS.role) || ''
  }
}

/**
 * 保存登录信息到 storage（登录成功后调用）
 * @param {Object} data - 后端返回的 { token, userId, username, nickname, role }
 */
function saveLoginData(data) {
  if (data.token) uni.setStorageSync(STORAGE_KEYS.token, data.token)
  if (data.userId !== undefined && data.userId !== null) uni.setStorageSync(STORAGE_KEYS.userId, data.userId)
  if (data.username) uni.setStorageSync(STORAGE_KEYS.username, data.username)
  if (data.nickname) uni.setStorageSync(STORAGE_KEYS.nickname, data.nickname)
  if (data.role) uni.setStorageSync(STORAGE_KEYS.role, data.role)
}

/**
 * 清除所有登录状态（退出登录时调用）
 */
function clearLoginData() {
  Object.keys(STORAGE_KEYS).forEach(function (k) {
    uni.removeStorageSync(STORAGE_KEYS[k])
  })
}

/**
 * 获取 displayName：nickname > username > "用户"
 */
function getDisplayName() {
  var user = getCachedUser()
  if (!user) return '未登录'
  return user.nickname || user.username || '用户'
}

module.exports = {
  STORAGE_KEYS: STORAGE_KEYS,
  isLogin: isLogin,
  getCachedUser: getCachedUser,
  saveLoginData: saveLoginData,
  clearLoginData: clearLoginData,
  getDisplayName: getDisplayName
}
