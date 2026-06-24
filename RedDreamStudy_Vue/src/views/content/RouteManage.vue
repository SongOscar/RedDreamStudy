<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">研学路线管理</span></div>
      <el-form :inline="true">
        <el-form-item label="路线名称"><el-input v-model="query.routeName" placeholder="请输入" /></el-form-item>
        <el-form-item label="路线类型">
          <el-select v-model="query.routeType" clearable placeholder="全部">
            <el-option v-for="t in routeTypes" :key="t.value" :label="t.label" :value="t.value" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="load">查询</el-button>
          <el-button type="success" @click="handleAdd">新增</el-button>
        </el-form-item>
      </el-form>
      <el-table :data="list" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="routeName" label="路线名称" />
        <el-table-column prop="routeType" label="类型" width="100">
          <template #default="{ row }">
            <el-tag>{{ routeTypes.find(t => t.value === row.routeType)?.label || row.routeType }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="days" label="天数" width="80" />
        <el-table-column prop="siteIds" label="场馆ID列表" />
        <el-table-column prop="description" label="描述" show-overflow-tooltip />
        <el-table-column prop="createTime" label="创建时间" width="160" />
        <el-table-column label="操作" width="180">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑路线' : '新增路线'" width="700px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="路线名称"><el-input v-model="form.routeName" /></el-form-item>
        <el-form-item label="路线类型">
          <el-select v-model="form.routeType">
            <el-option v-for="t in routeTypes" :key="t.value" :label="t.label" :value="t.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="天数"><el-input-number v-model="form.days" :min="1" /></el-form-item>
        <el-form-item label="场馆ID列表"><el-input v-model="form.siteIds" placeholder="逗号分隔，如 1,2,3" /></el-form-item>
        <el-form-item label="描述"><el-input v-model="form.description" type="textarea" :rows="3" /></el-form-item>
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
import { getRouteList, addRoute, updateRoute, deleteRoute } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const routeTypes = [
  { value: 'STUDY', label: '研学' },
  { value: 'PARTY', label: '党建' },
  { value: 'PERSONAL', label: '个人' }
]
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const query = ref({})
const dialogVisible = ref(false)
const form = ref({})

async function load() {
  const res = await getRouteList({ ...query.value, pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

function handleAdd() { form.value = { days: 1 }; dialogVisible.value = true }
function handleEdit(row) { form.value = { ...row }; dialogVisible.value = true }
async function handleSave() {
  if (form.value.id) await updateRoute(form.value)
  else await addRoute(form.value)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await deleteRoute(id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
