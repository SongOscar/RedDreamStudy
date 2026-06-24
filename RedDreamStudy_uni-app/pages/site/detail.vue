<template>
  <view class="container">
    <view class="header">
      <text class="name">{{ site.siteName }}</text>
      <text class="category">{{ site.category }}</text>
    </view>
    <view class="info">
      <text class="item">地址：{{ site.address }}</text>
      <text class="item">开放时间：{{ site.openTime }}</text>
      <text class="item">票价：¥{{ site.ticketPrice }}</text>
      <text class="item">限流：{{ site.limitPeople }}人/日</text>
    </view>
    <view class="intro">
      <text class="section-title">场馆介绍</text>
      <text class="content">{{ site.intro }}</text>
    </view>

    <!-- 操作按钮 -->
    <view class="action-bar">
      <view class="act-btn" @click="toggleCollect">
        <text class="act-icon">{{ collected ? '❤️' : '🤍' }}</text>
        <text class="act-text">{{ collected ? '已收藏' : '收藏' }}</text>
      </view>
      <button class="book-btn" type="primary" @click="book">立即预约</button>
    </view>

    <!-- 评论区域 -->
    <view class="comment-section">
      <text class="section-title">访客评论 ({{ commentList.length }})</text>
      <view class="comment-input-box">
        <textarea class="comment-input" v-model="commentText" placeholder="写下你的评论..." maxlength="500" />
        <button class="comment-submit" size="mini" @click="submitComment">发表</button>
      </view>
      <view class="comment-card" v-for="c in commentList" :key="c.id">
        <view class="comment-header">
          <text class="comment-user">用户{{ c.userId }}</text>
          <text class="comment-rating" v-if="c.rating">评分：{{ c.rating }}/5</text>
        </view>
        <text class="comment-content">{{ c.content }}</text>
        <text class="comment-time">{{ formatTime(c.createTime) }}</text>
      </view>
      <view class="no-comment" v-if="commentList.length === 0">
        <text>暂无评论，来说两句吧</text>
      </view>
    </view>
  </view>
</template>

<script>
var request = require('../../utils/request.js')
var API = request.API

export default {
  data() {
    return {
      siteId: '',
      site: {},
      collected: false,
      collectId: null,
      commentText: '',
      commentList: []
    }
  },
  onLoad(options) {
    var id = options && options.id
    if (id) {
      this.siteId = id
      this.loadDetail(id)
      this.loadComments(id)
      this.checkCollect(id)
    }
  },
  methods: {
    loadDetail(id) {
      var self = this
      request.get(API.PUBLIC_SITE_DETAIL + id).then(function(data) {
        self.site = data || {}
      })
    },
    loadComments(siteId) {
      var self = this
      request.get(API.PUBLIC_COMMENTS, { siteId: siteId, pageNum: 1, pageSize: 50 }).then(function(data) {
        self.commentList = data.rows || data.records || data || []
      })
    },
    checkCollect(siteId) {
      var self = this
      if (!request.requireLogin()) return
      request.get(API.MY_COLLECT_CHECK, { siteId: siteId }).then(function(data) {
        if (data) {
          self.collected = data.collected
          self.collectId = data.collectId
        }
      }).catch(function(){})
    },
    toggleCollect() {
      var self = this
      if (!request.requireLogin()) return
      if (self.collected) {
        request.del(API.MY_COLLECTS + '/' + self.collectId).then(function() {
          self.collected = false
          self.collectId = null
          uni.showToast({ title: '已取消收藏', icon: 'success' })
        })
      } else {
        request.post(API.MY_COLLECTS, { siteId: Number(self.siteId) }).then(function(data) {
          self.collected = true
          if (data && data.collectId) self.collectId = data.collectId
          uni.showToast({ title: '收藏成功', icon: 'success' })
        })
      }
    },
    submitComment() {
      var self = this
      if (!request.requireLogin()) return
      if (!self.commentText.trim()) {
        uni.showToast({ title: '请输入评论内容', icon: 'none' })
        return
      }
      request.post(API.MY_COMMENTS, {
        siteId: Number(self.siteId),
        content: self.commentText
      }).then(function() {
        uni.showToast({ title: '评论已提交，等待审核', icon: 'success' })
        self.commentText = ''
      })
    },
    formatTime(t) {
      if (!t) return ''
      return t.slice(0, 16)
    },
    book() {
      uni.navigateTo({ url: '/pages/order/book?siteId=' + (this.site.id || this.siteId) })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; padding-bottom: 300rpx; }
.header { margin-bottom: 24rpx; }
.name { font-size: 40rpx; font-weight: bold; color: #333; display: block; }
.category { font-size: 28rpx; color: #C62828; margin-top: 8rpx; display: block; }
.info { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 24rpx; }
.item { font-size: 28rpx; color: #555; display: block; margin-bottom: 12rpx; }
.intro { background: #fff; border-radius: 12rpx; padding: 24rpx; margin-bottom: 24rpx; }
.section-title { font-size: 32rpx; font-weight: bold; color: #333; margin-bottom: 16rpx; display: block; }
.content { font-size: 28rpx; color: #555; line-height: 1.8; }
.action-bar { display: flex; align-items: center; gap: 16rpx; margin-bottom: 32rpx; }
.act-btn { display: flex; align-items: center; padding: 16rpx 24rpx; background: #fff; border-radius: 48rpx; }
.act-icon { font-size: 36rpx; }
.act-text { font-size: 26rpx; color: #666; margin-left: 6rpx; }
.book-btn { flex: 1; background: #C62828; border-radius: 48rpx; }

.comment-section { background: #fff; border-radius: 12rpx; padding: 24rpx; }
.comment-input-box { display: flex; align-items: flex-start; gap: 12rpx; margin-bottom: 20rpx; }
.comment-input { flex: 1; border: 1rpx solid #e0e0e0; border-radius: 8rpx; padding: 16rpx; font-size: 26rpx; min-height: 80rpx; }
.comment-submit { background: #C62828; color: #fff; border: none; }
.comment-card { border-bottom: 1rpx solid #f0f0f0; padding: 16rpx 0; }
.comment-header { display: flex; justify-content: space-between; }
.comment-user { font-size: 26rpx; color: #C62828; font-weight: bold; }
.comment-rating { font-size: 22rpx; color: #999; }
.comment-content { font-size: 26rpx; color: #333; line-height: 1.6; margin-top: 8rpx; display: block; }
.comment-time { font-size: 22rpx; color: #999; margin-top: 4rpx; display: block; }
.no-comment { text-align: center; padding: 40rpx 0; color: #999; font-size: 26rpx; }
</style>
