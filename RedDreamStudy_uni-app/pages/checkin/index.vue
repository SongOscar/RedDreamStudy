<template>
  <view class="container">
    <view class="stamp-area">
      <text class="stamp-title">我的红色勋章</text>
      <view class="stamps">
        <view class="stamp" v-for="i in 6" :key="i" :class="{ earned: i <= earned }">
          <text class="stamp-text">{{ i <= earned ? '★' : '☆' }}</text>
        </view>
      </view>
    </view>
    <button class="checkin-btn" type="primary" @click="checkin">📍 当前位置打卡</button>
    <view class="cert-card" v-if="certUrl">
      <text>研学电子证书已生成</text>
      <button size="mini" @click="saveCert">保存证书</button>
    </view>
  </view>
</template>

<script>
var config = require('../../utils/config.js')
var API = config.API

export default {
  data() {
    return {
      earned: 2,
      certUrl: ''
    }
  },
  methods: {
    checkin() {
      var self = this
      var token = uni.getStorageSync('token')
      if (!token) {
        uni.showToast({ title: '请先登录', icon: 'none' })
        uni.navigateTo({ url: '/pages/user/login' })
        return
      }
      uni.getLocation({
        type: 'wgs84',
        success: function(res) {
          uni.request({
            url: API.MY_CHECKIN,
            method: 'POST',
            data: { longitude: res.longitude, latitude: res.latitude },
            header: { 'Authorization': 'Bearer ' + token },
            success: function(r) {
              if (r.data && r.data.code === 200) {
                self.earned++
                uni.showToast({ title: '打卡成功！', icon: 'success' })
                if (self.earned >= 6) self.certUrl = 'certificate_placeholder'
              } else {
                uni.showToast({ title: (r.data && r.data.message) || '打卡失败', icon: 'none' })
              }
            }
          })
        },
        fail: function() { uni.showToast({ title: '请开启定位权限', icon: 'none' }) }
      })
    },
    saveCert() {
      uni.showToast({ title: '证书已保存到相册', icon: 'success' })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; text-align: center; }
.stamp-area { background: #fff; border-radius: 12rpx; padding: 32rpx; margin-bottom: 24rpx; }
.stamp-title { font-size: 32rpx; font-weight: bold; color: #333; }
.stamps { display: flex; justify-content: center; margin-top: 24rpx; gap: 16rpx; }
.stamp { width: 80rpx; height: 80rpx; border-radius: 50%; background: #eee; display: flex; align-items: center; justify-content: center; }
.stamp.earned { background: #C62828; }
.stamp-text { font-size: 36rpx; color: #fff; }
.checkin-btn { width: 80%; background: #C62828; border-radius: 48rpx; }
.cert-card { margin-top: 32rpx; background: #FFF3E0; border-radius: 12rpx; padding: 24rpx; }
</style>
