import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/login', name: 'Login', component: () => import('../views/Login.vue'), meta: { noAuth: true } },
  { path: '/', component: () => import('../layouts/MainLayout.vue'), redirect: '/dashboard', children: [
    { path: 'dashboard', name: 'Dashboard', component: () => import('../views/Dashboard.vue'), meta: { title: '数据大屏' } },
    // System
    { path: 'system/users', name: 'UserManage', component: () => import('../views/system/UserManage.vue'), meta: { title: '用户管理' } },
    { path: 'system/roles', name: 'RoleManage', component: () => import('../views/system/RoleManage.vue'), meta: { title: '角色管理' } },
    { path: 'system/certificates', name: 'CertificateManage', component: () => import('../views/system/CertificateManage.vue'), meta: { title: '证书管理' } },
    // Content
    { path: 'content/sites', name: 'SiteManage', component: () => import('../views/content/SiteManage.vue'), meta: { title: '场馆管理' } },
    { path: 'content/history', name: 'HistoryManage', component: () => import('../views/content/HistoryManage.vue'), meta: { title: '党史知识' } },
    { path: 'content/diaries', name: 'DiaryAudit', component: () => import('../views/content/DiaryAudit.vue'), meta: { title: '感悟审核' } },
    { path: 'content/banners', name: 'BannerManage', component: () => import('../views/content/BannerManage.vue'), meta: { title: '轮播管理' } },
    { path: 'content/bulletins', name: 'BulletinManage', component: () => import('../views/content/BulletinManage.vue'), meta: { title: '公告管理' } },
    { path: 'content/routes', name: 'RouteManage', component: () => import('../views/content/RouteManage.vue'), meta: { title: '研学路线' } },
    { path: 'content/quiz', name: 'QuizManage', component: () => import('../views/content/QuizManage.vue'), meta: { title: '答题管理' } },
    { path: 'content/comments', name: 'CommentManage', component: () => import('../views/content/CommentManage.vue'), meta: { title: '评论管理' } },
    { path: 'content/creatives', name: 'CreativeManage', component: () => import('../views/content/CreativeManage.vue'), meta: { title: '创意作品' } },
    // Orders
    { path: 'order/applies', name: 'ApplyAudit', component: () => import('../views/order/ApplyAudit.vue'), meta: { title: '预约审核' } },
    { path: 'order/list', name: 'OrderList', component: () => import('../views/order/OrderList.vue'), meta: { title: '订单管理' } },
    { path: 'order/verify', name: 'OrderVerify', component: () => import('../views/order/OrderVerify.vue'), meta: { title: '核销管理' } },
    // Data
    { path: 'data/screen', name: 'DataScreen', component: () => import('../views/data/DataScreen.vue'), meta: { title: '研学数据大屏' } },
    { path: 'data/logs', name: 'OperationLog', component: () => import('../views/data/OperationLog.vue'), meta: { title: '操作日志' } },
    { path: 'data/checkins', name: 'CheckinRecord', component: () => import('../views/data/CheckinRecord.vue'), meta: { title: '签到记录' } },
    { path: 'data/notifications', name: 'NotificationManage', component: () => import('../views/data/NotificationManage.vue'), meta: { title: '通知管理' } },
    { path: 'data/behaviors', name: 'UserBehavior', component: () => import('../views/data/UserBehavior.vue'), meta: { title: '用户行为' } },
    { path: 'data/collects', name: 'UserCollect', component: () => import('../views/data/UserCollect.vue'), meta: { title: '用户收藏' } },
    // Ops
    { path: 'ops/sensitive', name: 'SensitiveWords', component: () => import('../views/ops/SensitiveWords.vue'), meta: { title: '敏感词管理' } },
    { path: 'ops/config', name: 'SysConfig', component: () => import('../views/ops/SysConfig.vue'), meta: { title: '系统配置' } },
    { path: 'ops/weights', name: 'RecommendWeight', component: () => import('../views/ops/RecommendWeight.vue'), meta: { title: '推荐权重' } },
  ]}
]

const router = createRouter({ history: createWebHistory(), routes })

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.meta.noAuth) return next()
  if (!token) return next('/login')
  next()
})

export default router
