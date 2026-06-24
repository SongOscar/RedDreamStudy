<template>
  <div class="page-container">
    <el-card>
      <div class="page-header">
        <span class="page-title">公告管理</span>
        <el-button type="primary" @click="handleAdd">发布公告</el-button>
      </div>
      <el-table :data="list" border>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="title" label="标题" />
        <el-table-column prop="createTime" label="发布时间" width="180" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '发布' : '草稿' }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialogVisible" title="发布公告" width="600px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="内容"><el-input v-model="form.content" type="textarea" :rows="5" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">发布</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getBulletins, addBulletin } from '../../api'
import { ElMessage } from 'element-plus'

const list = ref([])
const dialogVisible = ref(false)
const form = ref({})

async function load() {
  const res = await getBulletins({ pageNum: 1, pageSize: 50 })
  list.value = res.data?.rows || res.data || []
}

function handleAdd() { form.value = {}; dialogVisible.value = true }
async function handleSave() {
  await addBulletin(form.value)
  ElMessage.success('发布成功')
  dialogVisible.value = false
  load()
}

onMounted(load)
</script>
