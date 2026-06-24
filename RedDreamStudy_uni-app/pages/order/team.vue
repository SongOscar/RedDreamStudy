<template>
  <view class="container">
    <view class="card">
      <text class="title">团队研学报备</text>
      <input class="input" v-model="form.unitName" placeholder="学校/单位名称" />
      <input class="input" v-model="form.leaderName" placeholder="带队人姓名" />
      <input class="input" v-model="form.leaderPhone" placeholder="联系电话" />
      <input class="input" v-model="form.peopleCount" type="number" placeholder="团队人数" />
      <picker mode="date" @change="onDateChange">
        <view class="input">{{ form.visitDate || '选择到访日期' }}</view>
      </picker>
      <input class="input" v-model="form.remark" placeholder="备注" />
      <button class="submit" type="primary" @click="submit">提交报备</button>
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
      form: { unitName: '', leaderName: '', leaderPhone: '', peopleCount: 0, visitDate: '', remark: '' }
    }
  },
  onLoad(options) {
    if (options && options.siteId) {
      this.siteId = options.siteId
    }
  },
  methods: {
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
        url: API.PUBLIC_TEAM_APPLY,
        method: 'POST',
        data: {
          unitName: self.form.unitName,
          leaderName: self.form.leaderName,
          leaderPhone: self.form.leaderPhone,
          peopleCount: Number(self.form.peopleCount),
          visitDate: self.form.visitDate,
          siteId: Number(self.siteId),
          applyType: 'TEAM_STUDY'
        },
        header: { 'Authorization': 'Bearer ' + token },
        success: function(res) {
          if (res.data && res.data.code === 200) {
            uni.showToast({ title: '提交成功，等待审核', icon: 'success' })
            setTimeout(function() { uni.navigateBack() }, 1500)
          } else {
            uni.showToast({ title: (res.data && res.data.message) || '提交失败', icon: 'none' })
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
