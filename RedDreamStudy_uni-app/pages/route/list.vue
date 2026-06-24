<template>
  <view class="container">
    <view class="route-card" v-for="item in list" :key="item.id" @click="goDetail(item.id)">
      <image class="cover" :src="item.coverImage || '/static/route-default.png'" mode="aspectFill" />
      <view class="info">
        <text class="title">{{ item.routeName }}</text>
        <text class="desc">{{ (item.description || '').slice(0, 80) }}</text>
        <view class="meta">
          <text class="duration" v-if="item.duration">{{ item.duration }}</text>
          <text class="sites" v-if="item.siteCount">含 {{ item.siteCount }} 个场馆</text>
        </view>
      </view>
    </view>
    <view class="empty" v-if="!loading && list.length === 0">
      <text>暂无研学路线</text>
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
      request.get(API.PUBLIC_ROUTES, { pageNum: 1, pageSize: 20 }).then(function(data) {
        self.list = data.rows || data.records || data || []
      }).finally(function() {
        self.loading = false
      })
    },
    goDetail(id) {
      uni.navigateTo({ url: '/pages/route/detail?id=' + id })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.route-card { background: #fff; border-radius: 12rpx; margin-bottom: 20rpx; overflow: hidden; display: flex; }
.cover { width: 200rpx; height: 200rpx; flex-shrink: 0; }
.info { flex: 1; padding: 20rpx; display: flex; flex-direction: column; justify-content: space-between; }
.title { font-size: 30rpx; font-weight: bold; color: #C62828; display: block; }
.desc { font-size: 26rpx; color: #666; display: block; margin-top: 6rpx; }
.meta { display: flex; gap: 16rpx; margin-top: 8rpx; }
.meta text { font-size: 22rpx; color: #999; background: #F5F5F5; padding: 4rpx 12rpx; border-radius: 4rpx; }
.empty { text-align: center; padding: 100rpx 0; color: #999; }
</style>
