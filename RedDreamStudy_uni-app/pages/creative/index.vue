<template>
  <view class="container">
    <view class="creative-card" v-for="item in list" :key="item.id">
      <image class="image" :src="item.imageUrl" mode="aspectFill" @click="previewImage(item.imageUrl)" />
      <view class="info">
        <text class="title">{{ item.title }}</text>
        <text class="desc">{{ (item.description || '').slice(0, 80) }}</text>
        <text class="author" v-if="item.author">作者：{{ item.author }}</text>
      </view>
    </view>
    <view class="empty" v-if="!loading && list.length === 0">
      <text>暂无创意作品</text>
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
      request.get(API.PUBLIC_CREATIVES, { pageNum: 1, pageSize: 20 }).then(function(data) {
        self.list = data.rows || data.records || data || []
      }).finally(function() { self.loading = false })
    },
    previewImage(url) {
      uni.previewImage({ urls: [url], current: url })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.creative-card { background: #fff; border-radius: 12rpx; margin-bottom: 20rpx; overflow: hidden; display: flex; }
.image { width: 180rpx; height: 180rpx; flex-shrink: 0; }
.info { flex: 1; padding: 16rpx; display: flex; flex-direction: column; justify-content: center; }
.title { font-size: 28rpx; font-weight: bold; color: #C62828; display: block; }
.desc { font-size: 24rpx; color: #666; margin-top: 6rpx; display: block; }
.author { font-size: 22rpx; color: #999; margin-top: 6rpx; display: block; }
.empty { text-align: center; padding: 100rpx 0; color: #999; }
</style>
