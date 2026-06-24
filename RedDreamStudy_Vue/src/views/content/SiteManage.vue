<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">场馆管理</span></div>
      <el-form :inline="true">
        <el-form-item label="场馆名称"><el-input v-model="query.siteName" placeholder="请输入" /></el-form-item>
        <el-form-item label="分类">
          <el-select v-model="query.category" clearable placeholder="全部">
            <el-option v-for="c in categories" :key="c" :label="c" :value="c" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">查询</el-button>
          <el-button type="success" @click="handleAdd">新增</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="siteName" label="场馆名称" />
        <el-table-column prop="category" label="分类" width="100" />
        <el-table-column prop="address" label="地址" />
        <el-table-column prop="ticketPrice" label="票价" width="80" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '上架' : '下架' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" :type="row.status === 1 ? 'warning' : 'success'" @click="toggleStatus(row)">
              {{ row.status === 1 ? '下架' : '上架' }}
            </el-button>
            <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑场馆' : '新增场馆'" width="700px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="场馆名称"><el-input v-model="form.siteName" /></el-form-item>
        <el-form-item label="分类">
          <el-select v-model="form.category">
            <el-option v-for="c in categories" :key="c" :label="c" :value="c" />
          </el-select>
        </el-form-item>
        <el-form-item label="地址"><el-input v-model="form.address" /></el-form-item>
        <el-form-item label="票价"><el-input-number v-model="form.ticketPrice" :min="0" /></el-form-item>
        <el-form-item label="开放时间"><el-input v-model="form.openTime" /></el-form-item>
        <el-form-item label="限流人数"><el-input-number v-model="form.limitPeople" :min="0" /></el-form-item>
        <el-form-item label="经度"><el-input-number v-model="form.longitude" :precision="6" /></el-form-item>
        <el-form-item label="纬度"><el-input-number v-model="form.latitude" :precision="6" /></el-form-item>
        <el-form-item label="简介"><el-input v-model="form.intro" type="textarea" :rows="3" /></el-form-item>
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
import { getSiteList, addSite, updateSite, deleteSite, updateSiteStatus } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const categories = ['抗战', '党史', '乡村红色', '革命旧址']
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const query = ref({})
const dialogVisible = ref(false)
const form = ref({})

async function load() {
  const res = await getSiteList({ ...query.value, pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

function handleAdd() { form.value = { ticketPrice: 0, limitPeople: 0 }; dialogVisible.value = true }
function handleEdit(row) { form.value = { ...row }; dialogVisible.value = true }
async function handleSave() {
  if (form.value.id) await updateSite(form.value)
  else await addSite(form.value)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function toggleStatus(row) {
  const newStatus = row.status === 1 ? 0 : 1
  await updateSiteStatus(row.id, newStatus)
  ElMessage.success('操作成功')
  load()
}
async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await deleteSite(id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
