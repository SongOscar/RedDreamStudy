<template>
  <view class="container">
    <view class="cert-card" v-for="item in list" :key="item.id">
      <view class="cert-icon">🏅</view>
      <view class="info">
        <text class="cert-type">{{ certTypeName(item.certType) }}</text>
        <text class="cert-no">编号：{{ item.certNo || '--' }}</text>
        <text class="cert-time">获得时间：{{ formatTime(item.createTime) }}</text>
      </view>
      <button v-if="item.certUrl" class="view-btn" size="mini" @click="previewCert(item.certUrl)">查看</button>
    </view>
    <view class="empty" v-if="!loading && list.length === 0">
      <text>暂无证书，完成 5 次打卡可获得</text>
    </view>
  </view>
</template>

<script>
var request = require('../../utils/request.js')
var API = request.API

export default {
  data() {
    return { list: [], loading: true }
  },
  onLoad() {
    if (!request.requireLogin()) return
    this.loadList()
  },
  methods: {
    loadList() {
      var self = this
      self.loading = true
      request.get(API.MY_CERTIFICATES).then(function(data) {
        self.list = data || []
      }).finally(function() { self.loading = false })
    },
    certTypeName(type) {
      var map = { STUDY: '研学证书', PARTY: '党建证书', VISIT: '参观证书' }
      return map[type] || type || '证书'
    },
    formatTime(t) {
      if (!t) return ''
      return t.slice(0, 16)
    },
    previewCert(url) {
      uni.previewImage({ urls: [url], current: url })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.cert-card { background: linear-gradient(135deg, #FFF8E1, #FFECB3); border-radius: 12rpx; padding: 24rpx; margin-bottom: 20rpx; display: flex; align-items: center; gap: 16rpx; }
.cert-icon { font-size: 60rpx; }
.info { flex: 1; }
.cert-type { font-size: 30rpx; font-weight: bold; color: #C62828; display: block; }
.cert-no { font-size: 24rpx; color: #666; margin-top: 4rpx; display: block; }
.cert-time { font-size: 22rpx; color: #999; margin-top: 4rpx; display: block; }
.view-btn { background: #C62828; color: #fff; border: none; }
.empty { text-align: center; padding: 100rpx 0; color: #999; }
</style>
