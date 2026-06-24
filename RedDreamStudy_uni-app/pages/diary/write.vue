<template>
  <view class="container">
    <view class="card">
      <textarea class="textarea" v-model="content" placeholder="写下你的研学感悟..."
        maxlength="2000" auto-height />
      <view class="count">{{ content.length }}/2000</view>
      <button class="submit-btn" type="primary" @click="submit">发布</button>
    </view>
  </view>
</template>

<script>
var request = require('../../utils/request.js')
var API = request.API

export default {
  data() {
    return { content: '' }
  },
  onLoad() {
    if (!request.requireLogin()) uni.navigateBack()
  },
  methods: {
    submit() {
      var self = this
      if (!self.content.trim()) {
        uni.showToast({ title: '请输入内容', icon: 'none' })
        return
      }
      request.post(API.MY_DIARIES, { content: self.content }).then(function() {
        uni.showToast({ title: '发布成功', icon: 'success' })
        setTimeout(function() { uni.navigateBack() }, 1500)
      })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.card { background: #fff; border-radius: 12rpx; padding: 24rpx; }
.textarea { width: 100%; min-height: 300rpx; font-size: 28rpx; line-height: 1.8; }
.count { text-align: right; font-size: 22rpx; color: #999; margin-top: 10rpx; }
.submit-btn { width: 100%; background: #C62828; border-radius: 48rpx; margin-top: 32rpx; }
</style>
