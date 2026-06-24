<template>
  <view class="container">
    <image v-if="detail.coverImage" class="cover" :src="detail.coverImage" mode="aspectFill" />
    <view class="card">
      <text class="title">{{ detail.routeName }}</text>
      <view class="meta-bar">
        <text class="tag" v-if="detail.duration">时长：{{ detail.duration }}</text>
        <text class="tag" v-if="detail.siteCount">{{ detail.siteCount }} 个场馆</text>
        <text class="tag" v-if="detail.difficulty">难度：{{ detail.difficulty }}</text>
      </view>
      <text class="desc">{{ detail.description }}</text>
      <view v-if="detail.siteArrangement" class="sites-section">
        <text class="section-title">行程安排</text>
        <text class="site-text">{{ detail.siteArrangement }}</text>
      </view>
    </view>
    <button class="order-btn" type="primary" @click="goOrder">立即预约此路线</button>
  </view>
</template>

<script>
var request = require('../../utils/request.js')
var API = request.API

export default {
  data() {
    return { detail: {} }
  },
  onLoad(options) {
    if (options.id) this.loadDetail(options.id)
  },
  methods: {
    loadDetail(id) {
      var self = this
      uni.showLoading({ title: '加载中' })
      request.get(API.PUBLIC_ROUTE_DETAIL + id).then(function(data) {
        self.detail = data || {}
        if (self.detail.routeName) uni.setNavigationBarTitle({ title: self.detail.routeName })
      }).finally(function() { uni.hideLoading() })
    },
    goOrder() {
      uni.navigateTo({ url: '/pages/order/team' })
    }
  }
}
</script>

<style scoped>
.container { padding-bottom: 120rpx; }
.cover { width: 100%; height: 360rpx; }
.card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin: 24rpx; }
.title { font-size: 36rpx; font-weight: bold; color: #C62828; display: block; }
.meta-bar { display: flex; flex-wrap: wrap; gap: 10rpx; margin-top: 16rpx; }
.tag { font-size: 22rpx; color: #C62828; background: #FFEBEE; padding: 6rpx 16rpx; border-radius: 20rpx; }
.desc { font-size: 28rpx; color: #333; line-height: 1.8; margin-top: 20rpx; display: block; }
.section-title { font-size: 30rpx; font-weight: bold; color: #333; display: block; margin-top: 24rpx; }
.site-text { font-size: 26rpx; color: #666; line-height: 1.8; margin-top: 10rpx; display: block; }
.order-btn { position: fixed; bottom: 30rpx; left: 24rpx; right: 24rpx; background: #C62828; border-radius: 48rpx; }
</style>
