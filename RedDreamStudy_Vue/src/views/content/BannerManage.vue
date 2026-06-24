<template>
  <div class="page-container">
    <el-card>
      <div class="page-header">
        <span class="page-title">轮播图管理</span>
        <el-button type="primary" @click="handleAdd">新增轮播</el-button>
      </div>
      <el-table :data="list" border>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="title" label="标题" />
        <el-table-column prop="imageUrl" label="图片URL" show-overflow-tooltip />
        <el-table-column prop="sortOrder" label="排序" width="80" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '启用' : '停用' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑' : '新增'">
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="图片URL"><el-input v-model="form.imageUrl" /></el-form-item>
        <el-form-item label="链接URL"><el-input v-model="form.linkUrl" /></el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sortOrder" /></el-form-item>
        <el-form-item label="状态"><el-switch v-model="form.status" :active-value="1" :inactive-value="0" /></el-form-item>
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
import { getAdminBanners, addBanner, updateBanner, deleteBanner } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const list = ref([])
const dialogVisible = ref(false)
const form = ref({ sortOrder: 0, status: 1 })

async function load() {
  const res = await getAdminBanners()
  list.value = res.data || []
}

function handleAdd() { form.value = { sortOrder: 0, status: 1 }; dialogVisible.value = true }
function handleEdit(row) { form.value = { ...row }; dialogVisible.value = true }
async function handleSave() {
  if (form.value.id) await updateBanner(form.value)
  else await addBanner(form.value)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await deleteBanner(id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
