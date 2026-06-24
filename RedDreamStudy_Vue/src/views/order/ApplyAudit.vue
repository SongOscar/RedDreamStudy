<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">团队报备审核</span></div>
      <el-tabs v-model="tab" @tab-change="load">
        <el-tab-pane label="待审核" name="PENDING" />
        <el-tab-pane label="已通过" name="APPROVED" />
        <el-tab-pane label="已拒绝" name="REJECTED" />
      </el-tabs>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="unitName" label="单位名称" />
        <el-table-column prop="applyType" label="类型" width="80">
          <template #default="{ row }">
            <el-tag :type="row.applyType === 'STUDY' ? 'success' : ''">{{ row.applyType === 'STUDY' ? '研学' : '党建' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="peopleCount" label="人数" width="80" />
        <el-table-column prop="leaderName" label="带队人" width="100" />
        <el-table-column prop="leaderPhone" label="联系电话" width="130" />
        <el-table-column prop="visitDate" label="到访日期" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 'APPROVED' ? 'success' : row.status === 'REJECTED' ? 'danger' : 'warning'">
              {{ row.status === 'APPROVED' ? '已通过' : row.status === 'REJECTED' ? '已拒绝' : '待审核' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column v-if="tab === 'PENDING'" label="操作" width="160">
          <template #default="{ row }">
            <el-button size="small" type="success" @click="audit(row.id, 'APPROVED')">通过</el-button>
            <el-button size="small" type="danger" @click="audit(row.id, 'REJECTED')">拒绝</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAdminApplies, auditApply } from '../../api'
import { ElMessage } from 'element-plus'

const tab = ref('PENDING')
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

async function load() {
  const res = await getAdminApplies({ pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = (res.data?.rows || res.data || []).filter(r => r.status === tab.value)
  total.value = res.data?.total || 0
}

async function audit(id, status) {
  await auditApply(id, status)
  ElMessage.success('操作成功')
  load()
}

onMounted(load)
</script>
