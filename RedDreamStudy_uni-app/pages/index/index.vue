<template>
  <view>
    <!-- Banner -->
    <swiper :autoplay="true" circular class="banner">
      <block v-for="b in banners" :key="b.id">
        <swiper-item>
          <image :src="b.imageUrl" mode="aspectFill" class="banner-img" @error="onBannerError(b)" />
        </swiper-item>
      </block>
    </swiper>

    <!-- Quick entry -->
    <view class="quick-entry">
      <view class="entry-item" v-for="e in entries" :key="e.text" @click="navTo(e.path)">
        <text class="entry-icon">{{ e.icon }}</text>
        <text class="entry-text">{{ e.text }}</text>
      </view>
    </view>

    <!-- Hot Sites -->
    <view class="section-title">热门红色场馆</view>
    <view class="site-list">
      <view class="site-card" v-for="item in hotSites" :key="item.id" @click="navTo('/pages/site/detail?id=' + item.id)">
        <text class="site-name">{{ item.siteName }}</text>
        <text class="site-category">{{ item.category }}</text>
        <text class="site-addr">{{ item.address }}</text>
      </view>
    </view>

    <!-- Recommendations -->
    <view class="section-title">个性化推荐</view>
    <view class="site-list">
      <view class="site-card" v-for="item in recommendSites" :key="item.id" @click="navTo('/pages/site/detail?id=' + item.id)">
        <text class="site-name">{{ item.siteName }}</text>
        <text class="site-tag">根据您的{{ identityLabel }}推荐</text>
        <text class="site-addr">{{ item.address }}</text>
      </view>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      // 默认本地轮播图 fallback，API 成功后会覆盖
      banners: [
        { id: 1, imageUrl: '/static/banners/banner1.png' },
        { id: 2, imageUrl: '/static/banners/banner2.png' },
        { id: 3, imageUrl: '/static/banners/banner3.png' }
      ],
      entries: [
        { icon: '🏛', text: '场馆预约', path: '/pages/order/book' },
        { icon: '👥', text: '团队报备', path: '/pages/order/team' },
        { icon: '📍', text: '红色打卡', path: '/pages/checkin/index' },
        { icon: '📝', text: '党史答题', path: '/pages/study/quiz' }
      ],
      hotSites: [],
      recommendSites: [],
      identityLabel: '个人游客'
    }
  },
  onLoad() {
    var self = this
    uni.request({
      url: 'http://localhost:8080/api/public/banners',
      success: function(res) {
        var list = (res.data && res.data.data) || []
        if (!Array.isArray(list)) list = []
        self.banners = list.filter(Boolean).map(function(item) {
          return { id: item.id, imageUrl: item.imageUrl }
        })
      }
    })
    uni.request({
      url: 'http://localhost:8080/api/public/hot-sites?limit=4',
      success: function(res) {
        var raw = (res.data && res.data.data) || (res.data && Array.isArray(res.data) ? res.data.slice(0, 4) : null) || []
        self.hotSites = Array.isArray(raw) ? raw.filter(Boolean) : []
      }
    })
    uni.request({
      url: 'http://localhost:8080/api/public/recommend/personal',
      method: 'POST',
      data: { identityType: 'PERSONAL', longitude: 116.4, latitude: 39.9 },
      success: function(res) {
        var raw = (res.data && res.data.data) || (res.data && Array.isArray(res.data) ? res.data.slice(0, 4) : null) || []
        self.recommendSites = Array.isArray(raw) ? raw.filter(Boolean) : []
      }
    })
  },
  methods: {
    navTo(path) {
      uni.navigateTo({ url: path })
    },
    onBannerError(b) {
      console.error('Banner image load error:', b.imageUrl)
      // 远程图片加载失败时回退到本地占位图
      var fallbackMap = {
        1: '/static/banners/banner1.png',
        2: '/static/banners/banner2.png',
        3: '/static/banners/banner3.png'
      }
      var fallback = fallbackMap[b.id] || '/static/banners/banner1.png'
      if (b.imageUrl !== fallback) {
        b.imageUrl = fallback
      }
    }
  }
}
</script>

<style scoped>
.banner { width: 100%; height: 320rpx; }
.banner-img { width: 100%; height: 100%; }

.quick-entry { display: flex; padding: 24rpx; background: #fff; }
.entry-item { flex: 1; display: flex; flex-direction: column; align-items: center; }
.entry-icon { font-size: 48rpx; }
.entry-text { font-size: 24rpx; color: #333; margin-top: 8rpx; }

.section-title { padding: 24rpx 24rpx 12rpx; font-size: 32rpx; font-weight: bold; color: #333; }
.site-list { padding: 0 24rpx; }
.site-card { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 16rpx; box-shadow: 0 2rpx 8rpx rgba(0,0,0,0.06); }
.site-name { display: block; font-size: 30rpx; font-weight: bold; color: #333; }
.site-category { display: block; font-size: 24rpx; color: #C62828; margin-top: 6rpx; }
.site-tag { display: block; font-size: 22rpx; color: #FF9800; margin-top: 4rpx; }
.site-addr { display: block; font-size: 24rpx; color: #999; margin-top: 4rpx; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
</style>
