<template>
  <view>
    <view class="card" v-for="item in list" :key="item.id">
      <text class="title">{{ item.title }}</text>
      <text class="cat">{{ item.category }}</text>
      <text class="preview">{{ (item.content || '').slice(0, 120) }}...</text>
    </view>
  </view>
</template>

<script>
var config = require('../../utils/config.js')
var API = config.API

export default {
  data() {
    return {
      list: []
    }
  },
  onLoad() {
    var self = this
    uni.request({
      url: API.PUBLIC_HISTORY + '?pageNum=1&pageSize=20',
      success: function(res) {
        var data = res.data && res.data.data
        self.list = (data && data.records) || (data && data.rows) || data || []
      }
    })
  }
}
</script>

<style scoped>
.card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin: 16rpx 24rpx; box-shadow: 0 2rpx 8rpx rgba(0,0,0,0.06); }
.title { font-size: 30rpx; font-weight: bold; color: #333; display: block; }
.cat { font-size: 24rpx; color: #C62828; margin-top: 6rpx; display: block; }
.preview { font-size: 26rpx; color: #666; margin-top: 10rpx; display: block; line-height: 1.6; }
</style>
