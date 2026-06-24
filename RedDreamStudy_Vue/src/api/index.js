import request from '../utils/request'

// Auth
export const login = (data) => request.post('/api/auth/login', data)
export const register = (data) => request.post('/api/auth/register', data)
export const getUserInfo = () => request.get('/api/auth/userInfo')

// Red Sites
export const getSiteList = (params) => request.get('/api/public/sites', { params })
export const getSiteById = (id) => request.get(`/api/public/sites/${id}`)
export const getHotSites = (limit) => request.get('/api/public/hot-sites', { params: { limit } })
export const addSite = (data) => request.post('/api/admin/sites', data)
export const updateSite = (data) => request.put('/api/admin/sites', data)
export const deleteSite = (id) => request.delete(`/api/admin/sites/${id}`)
export const updateSiteStatus = (id, status) => request.put(`/api/admin/sites/${id}/status`, null, { params: { status } })

// Recommend
export const getPersonalRecommend = (data) => request.post('/api/public/recommend/personal', data)
export const getNearbySites = (params) => request.get('/api/public/recommend/nearby', { params })
export const getRoutes = (params) => request.get('/api/public/recommend/routes', { params })

// Orders
export const createOrder = (data) => request.post('/api/my/orders', data)
export const getMyOrders = (params) => request.get('/api/my/orders', { params })
export const payOrder = (id, payMethod) => request.put(`/api/my/orders/${id}/pay`, null, { params: { payMethod } })
export const getAdminOrders = (params) => request.get('/api/admin/orders', { params })
export const refundOrder = (id) => request.put(`/api/admin/orders/${id}/refund`)
export const verifyOrder = (orderNo) => request.put('/api/venue/orders/verify', null, { params: { orderNo } })

// Team Apply
export const applyTeam = (data) => request.post('/api/public/team-apply', data)
export const getMyApplies = (params) => request.get('/api/my/team-applies', { params })
export const getAdminApplies = (params) => request.get('/api/admin/team-applies', { params })
export const auditApply = (id, status) => request.put(`/api/admin/team-applies/${id}/audit`, null, { params: { status } })

// Diary
export const publishDiary = (data) => request.post('/api/my/diaries', data)
export const getPublicDiaries = (params) => request.get('/api/public/diaries', { params })
export const likeDiary = (id) => request.post(`/api/public/diaries/${id}/like`)
export const getAdminDiaries = (params) => request.get('/api/admin/diaries', { params })
export const auditDiary = (id, status) => request.put(`/api/admin/diaries/${id}/audit`, null, { params: { status } })

// History
export const getHistoryList = (params) => request.get('/api/public/history', { params })
export const getHistoryById = (id) => request.get(`/api/public/history/${id}`)
export const addHistory = (data) => request.post('/api/admin/history', data)
export const updateHistory = (data) => request.put('/api/admin/history', data)
export const deleteHistory = (id) => request.delete(`/api/admin/history/${id}`)

// Users
export const getUserPage = (params) => request.get('/api/admin/user/page', { params })
export const updateUser = (data) => request.put('/api/admin/user', data)
export const deleteUser = (id) => request.delete(`/api/admin/user/${id}`)

// Banners & Bulletins
export const getBanners = () => request.get('/api/public/banners')
export const getAdminBanners = () => request.get('/api/admin/banners')
export const addBanner = (data) => request.post('/api/admin/banners', data)
export const updateBanner = (data) => request.put('/api/admin/banners', data)
export const deleteBanner = (id) => request.delete(`/api/admin/banners/${id}`)
export const getBulletins = (params) => request.get('/api/public/bulletins', { params })
export const getAdminBulletins = (params) => request.get('/api/admin/bulletins', { params })
export const addBulletin = (data) => request.post('/api/admin/bulletins', data)

// Stats
export const getDashboardStats = () => request.get('/api/admin/stats/dashboard')

// Quiz
export const getQuestions = (params) => request.get('/api/public/quiz/questions', { params })
export const submitQuiz = (data) => request.post('/api/public/quiz/submit', data)

// SysConfig
export const getSysConfigList = (params) => request.get('/api/admin/sys-config', { params })
export const addSysConfig = (data) => request.post('/api/admin/sys-config', data)
export const updateSysConfig = (data) => request.put('/api/admin/sys-config', data)
export const deleteSysConfig = (id) => request.delete(`/api/admin/sys-config/${id}`)

// Comments
export const getCommentList = (params) => request.get('/api/admin/comments', { params })
export const auditComment = (id, status) => request.put(`/api/admin/comments/${id}/audit`, null, { params: { status } })
export const deleteComment = (id) => request.delete(`/api/admin/comments/${id}`)

// Study Routes
export const getRouteList = (params) => request.get('/api/public/routes', { params })
export const getRouteById = (id) => request.get(`/api/public/routes/${id}`)
export const addRoute = (data) => request.post('/api/admin/routes', data)
export const updateRoute = (data) => request.put('/api/admin/routes', data)
export const deleteRoute = (id) => request.delete(`/api/admin/routes/${id}`)

// Notifications
export const getMyNotifications = (params) => request.get('/api/my/notifications', { params })
export const readNotification = (id) => request.put(`/api/my/notifications/${id}/read`)
export const sendNotification = (data) => request.post('/api/admin/notifications', data)
export const getAdminNotifications = (params) => request.get('/api/admin/notifications', { params })

// Checkin
export const doCheckin = (data) => request.post('/api/my/checkin', data)
export const getCheckins = (params) => request.get('/api/my/checkins', { params })

// Upload
export const uploadImage = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/api/admin/upload/image', formData)
}

// Certificate
export const getCertList = (params) => request.get('/api/admin/certificates', { params })
export const addCert = (data) => request.post('/api/admin/certificates', data)
export const updateCert = (data) => request.put('/api/admin/certificates', data)
export const deleteCert = (id) => request.delete(`/api/admin/certificates/${id}`)

// Checkin (admin)
export const getAdminCheckins = (params) => request.get('/api/admin/checkins', { params })

// Creative
export const getCreativeList = (params) => request.get('/api/admin/creatives', { params })
export const addCreative = (data) => request.post('/api/admin/creatives', data)
export const updateCreative = (data) => request.put('/api/admin/creatives', data)
export const deleteCreative = (id) => request.delete(`/api/admin/creatives/${id}`)

// Quiz (admin)
export const getAdminQuestions = (params) => request.get('/api/admin/quiz/questions', { params })
export const addQuestion = (data) => request.post('/api/admin/quiz/questions', data)
export const updateQuestion = (data) => request.put('/api/admin/quiz/questions', data)
export const deleteQuestion = (id) => request.delete(`/api/admin/quiz/questions/${id}`)

// Recommend Weight
export const getWeightList = (params) => request.get('/api/admin/recommend-weights', { params })
export const addWeight = (data) => request.post('/api/admin/recommend-weights', data)
export const updateWeight = (data) => request.put('/api/admin/recommend-weights', data)
export const deleteWeight = (id) => request.delete(`/api/admin/recommend-weights/${id}`)

// User Behavior
export const getUserBehaviorList = (params) => request.get('/api/admin/user-behaviors', { params })

// User Collect
export const getUserCollectList = (params) => request.get('/api/admin/user-collects', { params })
