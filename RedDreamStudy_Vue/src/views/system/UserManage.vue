<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">用户管理</span></div>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="username" label="用户名" />
        <el-table-column prop="nickname" label="昵称" />
        <el-table-column prop="phone" label="手机号" />
        <el-table-column prop="identityType" label="身份类型" />
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
    <el-dialog v-model="dialogVisible" title="编辑用户">
      <el-form :model="form" label-width="80px">
        <el-form-item label="昵称"><el-input v-model="form.nickname" /></el-form-item>
        <el-form-item label="手机号"><el-input v-model="form.phone" /></el-form-item>
        <el-form-item label="身份类型">
          <el-select v-model="form.identityType">
            <el-option label="个人" value="PERSONAL" />
            <el-option label="研学" value="STUDY" />
            <el-option label="党建" value="PARTY" />
            <el-option label="管理员" value="ADMIN" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getUserPage, updateUser, deleteUser } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const dialogVisible = ref(false)
const form = ref({})

async function load() {
  const res = await getUserPage({ pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

function handleEdit(row) { form.value = { ...row }; dialogVisible.value = true }
async function handleSave() {
  await updateUser(form.value)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await deleteUser(id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
