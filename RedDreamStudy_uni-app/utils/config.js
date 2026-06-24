// 统一定义所有 API 路径，方便全局管理
var API_BASE = 'http://localhost:8080'

var API = {
  BASE: API_BASE,

  // ========== 认证 ==========
  AUTH_LOGIN: API_BASE + '/api/auth/login',
  AUTH_REGISTER: API_BASE + '/api/auth/register',
  AUTH_SMS_REGISTER: API_BASE + '/api/auth/sms/register',
  AUTH_USER_INFO: API_BASE + '/api/auth/userInfo',
  MY_INFO: API_BASE + '/api/my/info',

  // ========== Banner & 公告 ==========
  PUBLIC_BANNERS: API_BASE + '/api/public/banners',
  PUBLIC_BULLETINS: API_BASE + '/api/public/bulletins',

  // ========== 场馆 ==========
  PUBLIC_SITES: API_BASE + '/api/public/sites',
  PUBLIC_SITE_DETAIL: API_BASE + '/api/public/sites/',
  PUBLIC_HOT_SITES: API_BASE + '/api/public/hot-sites',

  // ========== 推荐 ==========
  RECOMMEND_PERSONAL: API_BASE + '/api/public/recommend/personal',
  RECOMMEND_NEARBY: API_BASE + '/api/public/recommend/nearby',
  RECOMMEND_ROUTES: API_BASE + '/api/public/recommend/routes',

  // ========== 研学路线 ==========
  PUBLIC_ROUTES: API_BASE + '/api/public/routes',
  PUBLIC_ROUTE_DETAIL: API_BASE + '/api/public/routes/',

  // ========== 党史知识 ==========
  PUBLIC_HISTORY: API_BASE + '/api/public/history',
  PUBLIC_HISTORY_DETAIL: API_BASE + '/api/public/history/',
  PUBLIC_HISTORY_CATEGORY: API_BASE + '/api/public/history/category/',

  // ========== 答题挑战 ==========
  PUBLIC_QUIZ_QUESTIONS: API_BASE + '/api/public/quiz/questions',
  PUBLIC_QUIZ_SUBMIT: API_BASE + '/api/public/quiz/submit',

  // ========== 文创作品 ==========
  PUBLIC_CREATIVES: API_BASE + '/api/public/creatives',

  // ========== 研学日记 ==========
  PUBLIC_DIARIES: API_BASE + '/api/public/diaries',
  MY_DIARIES: API_BASE + '/api/my/diaries',

  // ========== 预约 ==========
  MY_ORDERS: API_BASE + '/api/my/orders',

  // ========== 打卡 ==========
  MY_CHECKIN: API_BASE + '/api/my/checkin',
  MY_CHECKINS: API_BASE + '/api/my/checkins',

  // ========== 团队报备 ==========
  PUBLIC_TEAM_APPLY: API_BASE + '/api/public/team-apply',

  // ========== 评论 ==========
  PUBLIC_COMMENTS: API_BASE + '/api/public/comments',
  MY_COMMENTS: API_BASE + '/api/my/comments',

  // ========== 收藏 ==========
  MY_COLLECTS: API_BASE + '/api/my/collects',
  MY_COLLECT_CHECK: API_BASE + '/api/my/collects/check',

  // ========== 证书 ==========
  MY_CERTIFICATES: API_BASE + '/api/my/certificates',

  // ========== 通知 ==========
  MY_NOTIFICATIONS: API_BASE + '/api/my/notifications',
  MY_NOTIFICATION_READ: API_BASE + '/api/my/notifications/'
}

module.exports = {
  API_BASE: API_BASE,
  API: API
}
