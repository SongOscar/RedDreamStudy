<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">订单管理</span></div>
      <el-table :data="list" border stripe>
        <el-table-column prop="orderNo" label="订单编号" width="180" />
        <el-table-column prop="orderType" label="类型" width="80">
          <template #default="{ row }">
            <el-tag>{{ row.orderType === 'TICKET' ? '门票' : row.orderType === 'TEAM' ? '团队' : '文创' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="amount" label="金额" width="80" />
        <el-table-column prop="payMethod" label="支付方式" width="100" />
        <el-table-column prop="payStatus" label="支付状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.payStatus === 'PAID' ? 'success' : row.payStatus === 'REFUND' ? 'info' : 'warning'">
              {{ row.payStatus === 'PAID' ? '已支付' : row.payStatus === 'REFUND' ? '已退款' : '未支付' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="verifyStatus" label="核销状态" width="100" />
        <el-table-column prop="port" label="端口" width="80" />
        <el-table-column label="操作" width="100">
          <template #default="{ row }">
            <el-button v-if="row.payStatus === 'PAID'" size="small" type="warning" @click="handleRefund(row.id)">退款</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAdminOrders, refundOrder } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

async function load() {
  const res = await getAdminOrders({ pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data?.rows || res.data || []
  total.value = res.data?.total || 0
}

async function handleRefund(id) {
  await ElMessageBox.confirm('确认退款？', '提示', { type: 'warning' })
  await refundOrder(id)
  ElMessage.success('退款成功')
  load()
}

onMounted(load)
</script>
