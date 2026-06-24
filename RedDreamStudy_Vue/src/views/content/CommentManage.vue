<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">评论管理</span></div>
      <el-form :inline="true">
        <el-form-item label="用户ID"><el-input v-model="query.userId" placeholder="请输入" /></el-form-item>
        <el-form-item label="场馆ID"><el-input v-model="query.siteId" placeholder="请输入" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="query.status" clearable placeholder="全部">
            <el-option v-for="s in statusOpts" :key="s.value" :label="s.label" :value="s.value" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">查询</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="userId" label="用户ID" width="80" />
        <el-table-column prop="siteId" label="场馆ID" width="80" />
        <el-table-column prop="content" label="内容" show-overflow-tooltip />
        <el-table-column prop="rating" label="评分" width="80">
          <template #default="{ row }">
            <el-rate v-model="row.rating" disabled show-score text-color="#ff9900" />
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="statusType(row.status)">{{ statusLabel(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="时间" width="160" />
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button v-if="row.status === 'PENDING'" size="small" type="success" @click="handleAudit(row.id, 'APPROVED')">通过</el-button>
            <el-button v-if="row.status === 'PENDING'" size="small" type="warning" @click="handleAudit(row.id, 'REJECTED')">拒绝</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getCommentList, auditComment, deleteComment } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const statusOpts = [
  { value: 'PENDING', label: '待审核' },
  { value: 'APPROVED', label: '已通过' },
  { value: 'REJECTED', label: '已拒绝' }
]
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const query = ref({})

function statusType(s) { return s === 'APPROVED' ? 'success' : s === 'PENDING' ? 'warning' : 'danger' }
function statusLabel(s) { const f = statusOpts.find(o => o.value === s); return f ? f.label : s }

async function load() {
  const res = await getCommentList({ ...query.value, pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

async function handleAudit(id, status) {
  await auditComment(id, status)
  ElMessage.success('操作成功')
  load()
}

async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await deleteComment(id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
