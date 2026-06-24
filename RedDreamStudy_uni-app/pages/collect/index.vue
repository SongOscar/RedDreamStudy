<template>
  <view class="container">
    <view class="collect-card" v-for="item in list" :key="item.id" @click="goSite(item.siteId)">
      <text class="name" v-if="item.siteName">{{ item.siteName }}</text>
      <text class="name" v-else>场馆 #{{ item.siteId }}</text>
      <text class="time">{{ formatTime(item.createTime) }}</text>
      <text class="cancel" @click.stop="cancelCollect(item)">取消收藏</text>
    </view>
    <view class="empty" v-if="!loading && list.length === 0">
      <text>暂无收藏</text>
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
      request.get(API.MY_COLLECTS, { pageNum: 1, pageSize: 20 }).then(function(data) {
        self.list = data.rows || data.records || data || []
      }).finally(function() { self.loading = false })
    },
    cancelCollect(item) {
      var self = this
      request.del(API.MY_COLLECTS + '/' + item.id).then(function() {
        uni.showToast({ title: '已取消收藏', icon: 'success' })
        self.loadList()
      })
    },
    formatTime(t) {
      if (!t) return ''
      return t.slice(0, 16)
    },
    goSite(siteId) {
      uni.navigateTo({ url: '/pages/site/detail?id=' + siteId })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.collect-card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 16rpx; display: flex; align-items: center; justify-content: space-between; }
.name { font-size: 28rpx; font-weight: bold; color: #333; flex: 1; }
.time { font-size: 22rpx; color: #999; margin-right: 16rpx; }
.cancel { font-size: 24rpx; color: #C62828; }
.empty { text-align: center; padding: 100rpx 0; color: #999; }
</style>
