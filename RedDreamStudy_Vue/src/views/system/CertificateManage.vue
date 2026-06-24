<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">证书管理</span></div>
      <el-form :inline="true">
        <el-form-item label="用户ID"><el-input v-model="query.userId" placeholder="请输入" /></el-form-item>
        <el-form-item label="证书类型">
          <el-select v-model="query.certType" clearable placeholder="全部">
            <el-option v-for="t in certTypes" :key="t.value" :label="t.label" :value="t.value" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">查询</el-button>
          <el-button type="success" @click="handleAdd">新增</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="userId" label="用户ID" width="80" />
        <el-table-column prop="certType" label="证书类型" width="100">
          <template #default="{ row }">
            <el-tag>{{ certTypes.find(t => t.value === row.certType)?.label || row.certType }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="certNo" label="证书编号" />
        <el-table-column prop="certUrl" label="证书链接" show-overflow-tooltip />
        <el-table-column prop="createTime" label="颁发时间" width="160" />
        <el-table-column label="操作" width="180">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑证书' : '新增证书'" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="用户ID"><el-input-number v-model="form.userId" :min="1" /></el-form-item>
        <el-form-item label="证书类型">
          <el-select v-model="form.certType">
            <el-option v-for="t in certTypes" :key="t.value" :label="t.label" :value="t.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="证书编号"><el-input v-model="form.certNo" /></el-form-item>
        <el-form-item label="证书链接"><el-input v-model="form.certUrl" /></el-form-item>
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
import { getCertList, addCert, updateCert, deleteCert } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const certTypes = [
  { value: 'STUDY', label: '研学证书' },
  { value: 'PARTY', label: '党建证书' },
  { value: 'VISIT', label: '参访证书' }
]
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const query = ref({})
const dialogVisible = ref(false)
const form = ref({})

async function load() {
  const res = await getCertList({ ...query.value, pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

function handleAdd() { form.value = {}; dialogVisible.value = true }
function handleEdit(row) { form.value = { ...row }; dialogVisible.value = true }
async function handleSave() {
  if (form.value.id) await updateCert(form.value)
  else await addCert(form.value)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await deleteCert(id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
