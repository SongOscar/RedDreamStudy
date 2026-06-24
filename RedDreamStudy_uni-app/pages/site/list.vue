<template>
  <view>
    <view class="tabs">
      <text v-for="t in tabs" :key="t" :class="['tab', tab === t && 'active']" @click="switchTab(t)">{{ t }}</text>
    </view>
    <view class="list">
      <view class="card" v-for="item in list" :key="item.id" @click="navTo('../site/detail?id=' + item.id)">
        <text class="name">{{ item.siteName }}</text>
        <text class="cat">{{ item.category }}</text>
        <text class="addr">{{ item.address }}</text>
      </view>
    </view>
  </view>
</template>

<script>
var config = require('../../utils/config.js')
var API = config.API

export default {
  data() {
    return {
      tabs: ['全部', '革命旧址', '红色纪念馆', '红色乡村', '党史展馆'],
      tab: '全部',
      list: []
    }
  },
  onLoad() {
    this.loadSites()
  },
  methods: {
    navTo(url) { uni.navigateTo({ url: url }) },
    loadSites() {
      var category = this.tab === '全部' ? '' : this.tab
      var self = this
      uni.showLoading({ title: '加载中...' })
      uni.request({
        url: API.PUBLIC_SITES + '?category=' + encodeURIComponent(category) + '&pageNum=1&pageSize=20',
        success: function(res) {
          uni.hideLoading()
          var data = res.data
          if (data && data.code === 200) {
            // 后端返回 { code:200, data:{ total:xx, rows:[...] } }
            var rows = (data.data && data.data.rows) || (data.data && data.data.records) || data.data || []
            self.list = Array.isArray(rows) ? rows.filter(Boolean) : []
          } else {
            self.list = []
            uni.showToast({ title: data.message || '请求失败', icon: 'none' })
          }
        },
        fail: function(err) {
          uni.hideLoading()
          self.list = []
          uni.showToast({ title: '网络请求失败，请检查后端服务', icon: 'none', duration: 3000 })
          console.error('loadSites fail:', err)
        }
      })
    },
    switchTab(t) {
      this.tab = t
      this.loadSites()
    }
  }
}
</script>

<style scoped>
.tabs { display: flex; flex-direction: row; justify-content: space-around; background: #fff; padding: 16rpx 0; border-bottom: 1rpx solid #eee; }
.tab { flex: 1; text-align: center; font-size: 28rpx; color: #666; padding: 16rpx 0; }
.tab.active { color: #C62828; font-weight: bold; border-bottom: 4rpx solid #C62828; }
.list { padding: 24rpx; }
.card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 16rpx; box-shadow: 0 2rpx 8rpx rgba(0,0,0,0.06); }
.name { display: block; font-size: 30rpx; font-weight: bold; color: #333; }
.cat { display: block; font-size: 24rpx; color: #C62828; margin-top: 6rpx; }
.addr { display: block; font-size: 24rpx; color: #999; margin-top: 4rpx; }
</style>
