<template>
  <view class="container">
    <view class="diary-card" v-for="item in list" :key="item.id">
      <view class="header">
        <text class="nickname">{{ item.nickname || '用户' }}</text>
        <text class="time">{{ formatTime(item.createTime) }}</text>
      </view>
      <text class="content">{{ item.content }}</text>
      <view class="images" v-if="item.images">
        <image v-for="(img, idx) in parseImages(item.images)" :key="idx" :src="img" mode="aspectFill"
          class="diary-img" @click="previewImage(img)" />
      </view>
      <view class="actions">
        <text class="like-btn" @click="doLike(item)">
          {{ item.liked ? '❤️' : '🤍' }} {{ item.likeCount || 0 }}
        </text>
      </view>
    </view>
    <view class="empty" v-if="!loading && list.length === 0">
      <text>还没有研学感悟，快来分享吧</text>
    </view>
    <view class="fab" @click="goWrite">
      <text class="fab-icon">+</text>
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
  onLoad() { this.loadList() },
  onShow() { this.loadList() },
  methods: {
    loadList() {
      var self = this
      self.loading = true
      request.get(API.PUBLIC_DIARIES, { pageNum: 1, pageSize: 20 }).then(function(data) {
        self.list = data.rows || data.records || data || []
      }).finally(function() { self.loading = false })
    },
    parseImages(images) {
      if (!images) return []
      try { return typeof images === 'string' ? JSON.parse(images) : images } catch(e) { return [] }
    },
    formatTime(t) {
      if (!t) return ''
      return t.slice(0, 16)
    },
    previewImage(url) {
      uni.previewImage({ urls: [url], current: url })
    },
    doLike(item) {
      var self = this
      request.post(API.PUBLIC_DIARY_LIKE + item.id + '/like').then(function() {
        item.liked = !item.liked
        item.likeCount = (item.likeCount || 0) + (item.liked ? 1 : -1)
      })
    },
    goWrite() {
      if (!request.requireLogin()) return
      uni.navigateTo({ url: '/pages/diary/write' })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx 24rpx 120rpx; }
.diary-card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 20rpx; }
.header { display: flex; justify-content: space-between; margin-bottom: 12rpx; }
.nickname { font-size: 28rpx; color: #C62828; font-weight: bold; }
.time { font-size: 22rpx; color: #999; }
.content { font-size: 28rpx; color: #333; line-height: 1.8; display: block; }
.images { display: flex; flex-wrap: wrap; gap: 10rpx; margin-top: 16rpx; }
.diary-img { width: 160rpx; height: 160rpx; border-radius: 8rpx; }
.actions { margin-top: 16rpx; display: flex; }
.like-btn { font-size: 28rpx; }
.empty { text-align: center; padding: 100rpx 0; color: #999; }
.fab { position: fixed; right: 40rpx; bottom: 120rpx; width: 100rpx; height: 100rpx; background: #C62828; border-radius: 50%; display: flex; align-items: center; justify-content: center; box-shadow: 0 4rpx 16rpx rgba(198,40,40,0.4); z-index: 100; }
.fab-icon { font-size: 48rpx; color: #fff; line-height: 1; }
</style>
