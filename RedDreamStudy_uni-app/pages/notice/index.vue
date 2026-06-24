<template>
  <view class="container">
    <view class="notice-card" v-for="item in list" :key="item.id" :class="{ unread: !item.isRead }">
      <view class="header">
        <view class="dot" v-if="!item.isRead"></view>
        <text class="title">{{ item.title }}</text>
        <text class="time">{{ formatTime(item.createTime) }}</text>
      </view>
      <text class="content">{{ item.content }}</text>
    </view>
    <view class="empty" v-if="!loading && list.length === 0">
      <text>暂无消息通知</text>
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
      request.get(API.MY_NOTIFICATIONS, { pageNum: 1, pageSize: 20 }).then(function(data) {
        self.list = data.rows || data.records || data || []
      }).finally(function() { self.loading = false })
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
.notice-card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 16rpx; }
.notice-card.unread { background: #FFF8E1; border-left: 6rpx solid #C62828; }
.header { display: flex; align-items: center; gap: 10rpx; }
.dot { width: 12rpx; height: 12rpx; background: #C62828; border-radius: 50%; flex-shrink: 0; }
.title { font-size: 28rpx; font-weight: bold; color: #333; flex: 1; }
.time { font-size: 22rpx; color: #999; }
.content { font-size: 26rpx; color: #666; margin-top: 12rpx; line-height: 1.8; display: block; }
.empty { text-align: center; padding: 100rpx 0; color: #999; }
</style>
