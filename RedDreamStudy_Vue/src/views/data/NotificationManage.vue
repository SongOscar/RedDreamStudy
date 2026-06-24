<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">通知管理</span></div>
      <el-form :inline="true">
        <el-form-item label="用户ID"><el-input v-model="query.userId" placeholder="请输入" /></el-form-item>
        <el-form-item label="类型">
          <el-select v-model="query.type" clearable placeholder="全部">
            <el-option v-for="t in typeOpts" :key="t" :label="t" :value="t" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">查询</el-button>
          <el-button type="success" @click="handleSend">发送通知</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="userId" label="用户ID" width="80" />
        <el-table-column prop="title" label="标题" />
        <el-table-column prop="content" label="内容" show-overflow-tooltip />
        <el-table-column prop="type" label="类型" width="100" />
        <el-table-column prop="isRead" label="已读" width="80">
          <template #default="{ row }">
            <el-tag :type="row.isRead === 1 ? 'success' : 'info'">{{ row.isRead === 1 ? '已读' : '未读' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="发送时间" width="160" />
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
    <el-dialog v-model="dialogVisible" title="发送通知" width="600px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="用户ID"><el-input-number v-model="form.userId" :min="1" /></el-form-item>
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="类型"><el-input v-model="form.type" placeholder="如 SYSTEM/ORDER/REVIEW" /></el-form-item>
        <el-form-item label="内容"><el-input v-model="form.content" type="textarea" :rows="4" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">发送</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAdminNotifications, sendNotification } from '../../api'
import { ElMessage } from 'element-plus'

const typeOpts = ['SYSTEM', 'ORDER', 'REVIEW', 'CHECKIN']
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const query = ref({})
const dialogVisible = ref(false)
const form = ref({})

async function load() {
  const res = await getAdminNotifications({ ...query.value, pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

function handleSend() { form.value = {}; dialogVisible.value = true }
async function handleSave() {
  await sendNotification(form.value)
  ElMessage.success('发送成功')
  dialogVisible.value = false
  load()
}

onMounted(load)
</script>
