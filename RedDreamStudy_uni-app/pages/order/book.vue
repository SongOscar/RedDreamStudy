<template>
  <view class="container">
    <view class="card">
      <text class="title">参观预约</text>
      <picker mode="selector" :range="['个人参观','团队参观']" @change="onTypeChange">
        <view class="input">{{ form.orderType === 'GROUP' ? '团队参观' : '个人参观' }}</view>
      </picker>
      <picker mode="date" @change="onDateChange">
        <view class="input">{{ form.visitDate || '选择到访日期' }}</view>
      </picker>
      <input class="input" v-model="form.remark" placeholder="备注（可选）" />
      <button class="submit" type="primary" @click="submit">提交预约</button>
    </view>
  </view>
</template>

<script>
var config = require('../../utils/config.js')
var API = config.API

export default {
  data() {
    return {
      siteId: '',
      form: { orderType: 'PERSONAL', visitDate: '', remark: '', payMethod: 'WECHAT' }
    }
  },
  onLoad(options) {
    if (options && options.siteId) {
      this.siteId = options.siteId
    }
  },
  methods: {
    onTypeChange(e) { this.form.orderType = e.detail.value === 1 ? 'GROUP' : 'PERSONAL' },
    onDateChange(e) { this.form.visitDate = e.detail.value },
    submit() {
      var self = this
      var token = uni.getStorageSync('token')
      if (!token) {
        uni.showToast({ title: '请先登录', icon: 'none' })
        uni.navigateTo({ url: '/pages/user/login' })
        return
      }
      uni.request({
        url: API.MY_ORDERS,
        method: 'POST',
        data: {
          siteId: Number(self.siteId),
          orderType: self.form.orderType,
          visitDate: self.form.visitDate,
          remark: self.form.remark,
          payMethod: self.form.payMethod
        },
        header: { 'Authorization': 'Bearer ' + token },
        success: function(res) {
          if (res.data && res.data.code === 200) {
            uni.showToast({ title: '预约成功', icon: 'success' })
            setTimeout(function() { uni.navigateBack() }, 1500)
          } else {
            uni.showToast({ title: (res.data && res.data.message) || '预约失败', icon: 'none' })
          }
        },
        fail: function() { uni.showToast({ title: '网络错误', icon: 'error' }) }
      })
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.card { background: #fff; border-radius: 12rpx; padding: 24rpx; }
.title { font-size: 32rpx; font-weight: bold; color: #333; margin-bottom: 24rpx; display: block; }
.input { border: 1rpx solid #e0e0e0; border-radius: 8rpx; padding: 20rpx; margin-bottom: 16rpx; font-size: 28rpx; }
.submit { width: 100%; background: #C62828; border-radius: 48rpx; margin-top: 24rpx; }
</style>
