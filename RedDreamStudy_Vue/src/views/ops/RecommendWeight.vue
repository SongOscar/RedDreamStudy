<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">推荐权重管理</span></div>
      <el-form :inline="true">
        <el-form-item label="场馆ID"><el-input v-model="query.siteId" placeholder="请输入" /></el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">查询</el-button>
          <el-button type="success" @click="handleAdd">新增</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="siteId" label="场馆ID" width="80" />
        <el-table-column prop="manualWeight" label="人工权重" width="100" />
        <el-table-column prop="algoWeight" label="算法权重" width="100" />
        <el-table-column prop="finalWeight" label="最终权重" width="100">
          <template #default="{ row }">
            <el-tag type="danger">{{ row.finalWeight }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="160" />
        <el-table-column prop="updateTime" label="更新时间" width="160" />
        <el-table-column label="操作" width="180">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑权重' : '新增权重'" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="场馆ID"><el-input-number v-model="form.siteId" :min="1" /></el-form-item>
        <el-form-item label="人工权重"><el-input-number v-model="form.manualWeight" :min="0" /></el-form-item>
        <el-form-item label="算法权重"><el-input-number v-model="form.algoWeight" :min="0" /></el-form-item>
        <el-form-item label="最终权重"><el-input-number v-model="form.finalWeight" :min="0" /></el-form-item>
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
import { getWeightList, addWeight, updateWeight, deleteWeight } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const query = ref({})
const dialogVisible = ref(false)
const form = ref({})

async function load() {
  const res = await getWeightList({ ...query.value, pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

function handleAdd() { form.value = { manualWeight: 0, algoWeight: 0, finalWeight: 0 }; dialogVisible.value = true }
function handleEdit(row) { form.value = { ...row }; dialogVisible.value = true }
async function handleSave() {
  if (form.value.id) await updateWeight(form.value)
  else await addWeight(form.value)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await deleteWeight(id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
