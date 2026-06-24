<template>
  <view class="container">
    <view class="profile-card" @click="navLogin" v-if="!isLogin">
      <text class="avatar-text">未登录</text>
      <text class="tip">点击登录，体验红色研学之旅</text>
    </view>
    <view class="profile-card" v-else @click="goEdit">
      <text class="avatar-text">{{ user.nickname || user.username || '用户' }}</text>
      <text class="tip">身份：{{ identityMap[user.identityType] || '个人游客' }}</text>
    </view>

    <!-- 统计概览 -->
    <view class="stat-row" v-if="isLogin">
      <view class="stat-item" @click="navTo('/pages/order/list')">
        <text class="stat-num">{{ stats.orderCount || 0 }}</text>
        <text class="stat-label">预约</text>
      </view>
      <view class="stat-item" @click="navTo('/pages/collect/index')">
        <text class="stat-num">{{ stats.collectCount || 0 }}</text>
        <text class="stat-label">收藏</text>
      </view>
      <view class="stat-item" @click="navTo('/pages/checkin/index')">
        <text class="stat-num">{{ stats.checkinCount || 0 }}</text>
        <text class="stat-label">打卡</text>
      </view>
      <view class="stat-item" @click="navTo('/pages/certificate/index')">
        <text class="stat-num">{{ stats.certCount || 0 }}</text>
        <text class="stat-label">证书</text>
      </view>
    </view>

    <!-- 菜单列表 -->
    <view class="menu-group">
      <text class="group-title">研学服务</text>
      <view class="menu-item" @click="navTo('/pages/order/list')">
        <text class="menu-text">📋 我的预约</text><text class="arrow">›</text>
      </view>
      <view class="menu-item" @click="navTo('/pages/checkin/index')">
        <text class="menu-text">📍 红色打卡</text><text class="arrow">›</text>
      </view>
      <view class="menu-item" @click="navTo('/pages/study/quiz')">
        <text class="menu-text">📝 党史答题</text><text class="arrow">›</text>
      </view>
      <view class="menu-item" @click="navTo('/pages/route/list')">
        <text class="menu-text">🗺️ 研学路线</text><text class="arrow">›</text>
      </view>
    </view>

    <view class="menu-group">
      <text class="group-title">互动社区</text>
      <view class="menu-item" @click="navTo('/pages/diary/list')">
        <text class="menu-text">❤️ 研学感悟</text><text class="arrow">›</text>
      </view>
      <view class="menu-item" @click="navTo('/pages/collect/index')">
        <text class="menu-text">⭐ 我的收藏</text><text class="arrow">›</text>
      </view>
      <view class="menu-item" @click="navTo('/pages/certificate/index')">
        <text class="menu-text">🎖️ 我的证书</text><text class="arrow">›</text>
      </view>
    </view>

    <view class="menu-group">
      <text class="group-title">消息与设置</text>
      <view class="menu-item" @click="navTo('/pages/notice/index')">
        <text class="menu-text">🔔 消息通知</text><text class="arrow">›</text>
      </view>
      <view class="menu-item" @click="navTo('/pages/bulletin/index')">
        <text class="menu-text">📢 系统公告</text><text class="arrow">›</text>
      </view>
      <view class="menu-item" @click="navTo('/pages/user/edit')">
        <text class="menu-text">✏️ 编辑资料</text><text class="arrow">›</text>
      </view>
    </view>

    <button v-if="isLogin" class="logout-btn" @click="logout">退出登录</button>
  </view>
</template>

<script>
var request = require('../../utils/request.js')
var API = request.API

export default {
  data() {
    return {
      isLogin: false,
      user: {},
      stats: {},
      identityMap: {
        PERSONAL: '个人游客', STUDY: '研学团队', PARTY: '党建团队',
        SITE_ADMIN: '场馆管理员', SUPER_ADMIN: '超级管理员'
      }
    }
  },
  onShow() {
    // 每次页面显示时从 storage 同步登录状态，解决 computed + uni.getStorageSync 非响应式问题
    this.isLogin = !!uni.getStorageSync('token')
    if (this.isLogin) this.loadUserInfo()
  },
  methods: {
    loadUserInfo() {
      var self = this
      request.get(API.MY_INFO).then(function(data) {
        if (data) self.user = data
      }).catch(function(){})
    },
    navTo(path) {
      if (!this.isLogin && path !== '/pages/bulletin/index') {
        uni.navigateTo({ url: '/pages/user/login' })
        return
      }
      uni.navigateTo({ url: path })
    },
    goEdit() { uni.navigateTo({ url: '/pages/user/edit' }) },
    navLogin() { uni.navigateTo({ url: '/pages/user/login' }) },
    logout() {
      uni.removeStorageSync('token')
      uni.removeStorageSync('userId')
      this.isLogin = false
      this.user = {}
      uni.showToast({ title: '已退出', icon: 'none' })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; padding-bottom: 60rpx; }
.profile-card { background: linear-gradient(135deg, #C62828, #E53935); border-radius: 16rpx; padding: 40rpx; margin-bottom: 24rpx; }
.avatar-text { font-size: 36rpx; color: #fff; font-weight: bold; display: block; }
.tip { font-size: 24rpx; color: rgba(255,255,255,0.8); margin-top: 8rpx; display: block; }

.stat-row { display: flex; background: #fff; border-radius: 12rpx; padding: 20rpx 0; margin-bottom: 20rpx; }
.stat-item { flex: 1; text-align: center; }
.stat-num { font-size: 36rpx; font-weight: bold; color: #C62828; display: block; }
.stat-label { font-size: 22rpx; color: #999; margin-top: 4rpx; display: block; }

.menu-group { background: #fff; border-radius: 12rpx; margin-bottom: 16rpx; overflow: hidden; }
.group-title { font-size: 26rpx; color: #999; padding: 20rpx 24rpx 10rpx; display: block; }
.menu-item { display: flex; align-items: center; padding: 26rpx 24rpx; border-bottom: 1rpx solid #f5f5f5; }
.menu-item:last-child { border-bottom: none; }
.menu-text { flex: 1; font-size: 28rpx; color: #333; }
.arrow { font-size: 36rpx; color: #ccc; }

.logout-btn { width: 80%; margin-top: 32rpx; background: #eee; color: #999; border-radius: 48rpx; }
</style>
