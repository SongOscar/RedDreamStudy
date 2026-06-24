<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">研学感悟审核</span></div>
      <el-tabs v-model="tab" @tab-change="load">
        <el-tab-pane label="待审核" name="PENDING" />
        <el-tab-pane label="已通过" name="APPROVED" />
        <el-tab-pane label="已拒绝" name="REJECTED" />
      </el-tabs>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="content" label="内容" show-overflow-tooltip />
        <el-table-column prop="likeCount" label="点赞" width="80" />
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
import { getPublicDiaries, auditDiary } from '../../api'
import { ElMessage } from 'element-plus'

const tab = ref('PENDING')
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)

async function load() {
  const res = await getPublicDiaries({ pageNum: pageNum.value, pageSize: pageSize.value, status: tab.value })
  list.value = (res.data?.rows || []).filter(r => r.status === tab.value || !tab.value)
  total.value = res.data?.total || 0
}

async function audit(id, status) {
  await auditDiary(id, status)
  ElMessage.success('操作成功')
  load()
}

onMounted(load)
</script>
