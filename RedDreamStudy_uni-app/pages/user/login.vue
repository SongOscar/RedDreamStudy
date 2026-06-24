<template>
  <view class="container">
    <view class="card">
      <text class="app-name">薪火赓续</text>
      <text class="slogan">红色初心筑梦研学</text>

      <!-- 微信小程序：仅微信一键授权登录 -->
      <!-- #ifdef MP-WEIXIN -->
      <view class="wx-only">
        <text class="wx-tip">授权微信手机号，一键登录</text>
        <button
          class="wx-btn"
          open-type="getPhoneNumber"
          @getphonenumber="onGetPhoneNumber"
        >
          微信手机号一键登录
        </button>
      </view>
      <!-- #endif -->

      <!-- H5 / App：保留账号密码登录 -->
      <!-- #ifndef MP-WEIXIN -->
      <input class="input" v-model="username" placeholder="用户名" />
      <input class="input" v-model="password" type="password" placeholder="密码" />
      <button class="login-btn" type="primary" @click="login">登录</button>
      <!-- #endif -->
    </view>
  </view>
</template>

<script>
const API_BASE = 'http://localhost:8080'

export default {
  data() {
    return {
      username: '',
      password: ''
    }
  },
  methods: {
    // H5/App 账号密码登录
    login() {
      var self = this
      uni.request({
        url: API_BASE + '/api/auth/login',
        method: 'POST',
        data: { username: self.username, password: self.password },
        success: function (res) {
          if (res.data && res.data.code === 200) {
            uni.setStorageSync('token', res.data.data.token)
            if (res.data.data.userId) uni.setStorageSync('userId', res.data.data.userId)
            uni.showToast({ title: '登录成功', icon: 'success' })
            setTimeout(function () { uni.switchTab({ url: '/pages/index/index' }) }, 1000)
          } else {
            uni.showToast({ title: (res.data && res.data.message) || '登录失败', icon: 'none' })
          }
        },
        fail: function () { uni.showToast({ title: '网络错误', icon: 'none' }) }
      })
    },

    // 微信小程序：wx.login + wx.getPhoneNumber 一键授权
    onGetPhoneNumber(e) {
      var self = this
      if (e.detail.errMsg && e.detail.errMsg.indexOf('deny') > -1) {
        uni.showToast({ title: '需要授权手机号才能登录', icon: 'none' })
        return
      }
      // Step 1: wx.login 获取 code
      uni.login({
        provider: 'weixin',
        success: function (loginRes) {
          var code = loginRes.code
          // Step 2: 将 code + 加密手机号数据发给后端
          uni.request({
            url: API_BASE + '/api/auth/wechat-login',
            method: 'POST',
            data: {
              code: code,
              encryptedData: e.detail.encryptedData,
              iv: e.detail.iv
            },
            success: function (res) {
              if (res.data && res.data.code === 200) {
                var data = res.data.data
                uni.setStorageSync('token', data.token)
                if (data.userId) uni.setStorageSync('userId', data.userId)
                uni.showToast({ title: '登录成功', icon: 'success' })
                setTimeout(function () {
                  uni.switchTab({ url: '/pages/index/index' })
                }, 1000)
              } else {
                uni.showToast({
                  title: (res.data && res.data.message) || '授权登录失败',
                  icon: 'none'
                })
              }
            },
            fail: function () { uni.showToast({ title: '网络错误', icon: 'none' }) }
          })
        },
        fail: function () { uni.showToast({ title: '微信登录失败', icon: 'none' }) }
      })
    }
  }
}
</script>

<style scoped>
.container { display: flex; justify-content: center; align-items: center; height: 100vh; padding: 48rpx; }
.card { width: 100%; background: #fff; border-radius: 24rpx; padding: 48rpx; box-shadow: 0 4rpx 20rpx rgba(0,0,0,0.08); text-align: center; }
.app-name { font-size: 48rpx; font-weight: bold; color: #C62828; display: block; }
.slogan { font-size: 28rpx; color: #999; display: block; margin-top: 8rpx; margin-bottom: 48rpx; }
.input { border: 1rpx solid #e0e0e0; border-radius: 8rpx; padding: 24rpx; margin-bottom: 20rpx; font-size: 28rpx; text-align: left; }
.login-btn { width: 100%; background: #C62828; border-radius: 48rpx; }

.wx-only { display: flex; flex-direction: column; align-items: center; }
.wx-tip { font-size: 28rpx; color: #666; margin-bottom: 32rpx; display: block; }
.wx-btn { width: 100%; background: #07C160; color: #fff; border-radius: 48rpx; font-size: 30rpx; }
</style>
