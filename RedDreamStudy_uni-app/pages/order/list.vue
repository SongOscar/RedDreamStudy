<template>
  <view class="container">
    <view class="order-card" v-for="item in list" :key="item.id">
      <view class="header">
        <text class="site">场馆 #{{ item.siteId }}</text>
        <text class="status" :class="item.status === 'PENDING' ? 'pending' : item.status === 'PAID' ? 'paid' : ''">{{ statusText(item.status) }}</text>
      </view>
      <view class="info">
        <text class="type">{{ item.orderType === 'GROUP' ? '团队参观' : '个人参观' }}</text>
        <text class="date">到访日期：{{ item.visitDate }}</text>
        <text class="time">预约时间：{{ formatTime(item.createTime) }}</text>
      </view>
      <view class="actions" v-if="item.status === 'PENDING'">
        <button class="pay-btn" size="mini" @click="pay(item)">立即支付</button>
      </view>
    </view>
    <view class="empty" v-if="!loading && list.length === 0">
      <text>暂无预约记录</text>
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
  },
  onShow() {
    this.loadList()
  },
  methods: {
    loadList() {
      var self = this
      self.loading = true
      request.get(API.MY_ORDERS, { pageNum: 1, pageSize: 20 }).then(function(data) {
        self.list = data.rows || data.records || data || []
      }).finally(function() { self.loading = false })
    },
    pay(item) {
      var self = this
      request.put(API.MY_ORDERS + '/' + item.id + '/pay').then(function() {
        uni.showToast({ title: '支付成功', icon: 'success' })
        self.loadList()
      })
    },
    statusText(s) {
      var map = { PENDING: '待支付', PAID: '已支付', CANCELLED: '已取消', FINISHED: '已完成' }
      return map[s] || s || '--'
    },
    statusClass(s) {
      if (s === 'PENDING') return 'pending'
      if (s === 'PAID') return 'paid'
      return ''
    },
    formatTime(t) {
      if (!t) return ''
      return t.slice(0, 16)
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.order-card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 16rpx; }
.header { display: flex; justify-content: space-between; align-items: center; }
.site { font-size: 28rpx; font-weight: bold; color: #C62828; }
.status { font-size: 24rpx; padding: 4rpx 16rpx; border-radius: 20rpx; }
.status.pending { background: #FFF3E0; color: #E65100; }
.status.paid { background: #E8F5E9; color: #2E7D32; }
.info { margin-top: 12rpx; }
.info text { font-size: 26rpx; color: #666; display: block; margin-top: 4rpx; }
.actions { margin-top: 16rpx; display: flex; justify-content: flex-end; }
.pay-btn { background: #C62828; color: #fff; border: none; }
.empty { text-align: center; padding: 100rpx 0; color: #999; }
</style>
