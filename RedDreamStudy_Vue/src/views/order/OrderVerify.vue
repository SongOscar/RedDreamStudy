<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">现场核销</span></div>
      <el-form :inline="true">
        <el-form-item label="订单编号"><el-input v-model="orderNo" placeholder="请输入核销码" /></el-form-item>
        <el-form-item><el-button type="primary" @click="handleVerify">核销</el-button></el-form-item>
      </el-form>
      <el-alert v-if="result" :type="result.type" :title="result.msg" :closable="false" />
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { verifyOrder } from '../../api'

const orderNo = ref('')
const result = ref(null)

async function handleVerify() {
  if (!orderNo.value) return
  try {
    await verifyOrder(orderNo.value)
    result.value = { type: 'success', msg: '核销成功' }
  } catch {
    result.value = { type: 'error', msg: '核销失败' }
  }
}
</script>
