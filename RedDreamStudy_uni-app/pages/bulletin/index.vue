<template>
  <view class="container">
    <view class="bulletin-card" v-for="item in list" :key="item.id">
      <text class="title">{{ item.title }}</text>
      <text class="time">{{ formatTime(item.createTime) }}</text>
      <text class="content">{{ item.content }}</text>
    </view>
    <view class="empty" v-if="!loading && list.length === 0">
      <text>暂无公告</text>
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
    this.loadList()
  },
  methods: {
    loadList() {
      var self = this
      self.loading = true
      request.get(API.PUBLIC_BULLETINS, { pageNum: 1, pageSize: 20 }).then(function(data) {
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
.bulletin-card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 16rpx; border-left: 6rpx solid #C62828; }
.title { font-size: 30rpx; font-weight: bold; color: #333; display: block; }
.time { font-size: 22rpx; color: #999; margin-top: 6rpx; display: block; }
.content { font-size: 26rpx; color: #666; margin-top: 12rpx; line-height: 1.8; display: block; }
.empty { text-align: center; padding: 100rpx 0; color: #999; }
</style>
