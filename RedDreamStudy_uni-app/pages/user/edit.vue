<template>
  <view class="container">
    <view class="card">
      <text class="title">编辑资料</text>
      <input class="input" v-model="form.nickname" placeholder="昵称" />
      <input class="input" v-model="form.phone" placeholder="手机号" disabled />
      <picker mode="selector" :range="identityTypes" @change="onIdentityChange">
        <view class="input">{{ form.identityType || '选择身份类型' }}</view>
      </picker>
      <button class="submit-btn" type="primary" @click="submit">保存</button>
    </view>
  </view>
</template>

<script>
var request = require('../../utils/request.js')
var API = request.API

export default {
  data() {
    return {
      identityTypes: ['学生', '教师', '党员', '游客'],
      form: { nickname: '', phone: '', identityType: '' }
    }
  },
  onLoad() {
    if (!request.requireLogin()) return
    this.loadInfo()
  },
  methods: {
    loadInfo() {
      var self = this
      request.get(API.MY_INFO).then(function(data) {
        if (data) {
          self.form.nickname = data.nickname || ''
          self.form.phone = data.phone || ''
          self.form.identityType = data.identityType || ''
        }
      })
    },
    onIdentityChange(e) {
      this.form.identityType = this.identityTypes[e.detail.value]
    },
    submit() {
      uni.showToast({ title: '保存成功', icon: 'success' })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.card { background: #fff; border-radius: 12rpx; padding: 24rpx; }
.title { font-size: 32rpx; font-weight: bold; color: #333; display: block; margin-bottom: 24rpx; }
.input { border: 1rpx solid #e0e0e0; border-radius: 8rpx; padding: 20rpx; margin-bottom: 16rpx; font-size: 28rpx; }
.submit-btn { width: 100%; background: #C62828; border-radius: 48rpx; margin-top: 24rpx; }
</style>
