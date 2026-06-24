<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">答题管理</span></div>
      <el-form :inline="true">
        <el-form-item label="题目"><el-input v-model="query.question" placeholder="请输入" /></el-form-item>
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
        <el-table-column prop="question" label="题目" show-overflow-tooltip />
        <el-table-column prop="answer" label="答案" width="80" />
        <el-table-column prop="category" label="分类" width="100" />
        <el-table-column label="选项" min-width="200">
          <template #default="{ row }">
            A.{{ row.optionA }} B.{{ row.optionB }} C.{{ row.optionC }} D.{{ row.optionD }}
          </template>
        </el-table-column>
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
    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑题目' : '新增题目'" width="700px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="题目"><el-input v-model="form.question" /></el-form-item>
        <el-form-item label="分类">
          <el-select v-model="form.category">
            <el-option v-for="c in categories" :key="c" :label="c" :value="c" />
          </el-select>
        </el-form-item>
        <el-form-item label="选项A"><el-input v-model="form.optionA" /></el-form-item>
        <el-form-item label="选项B"><el-input v-model="form.optionB" /></el-form-item>
        <el-form-item label="选项C"><el-input v-model="form.optionC" /></el-form-item>
        <el-form-item label="选项D"><el-input v-model="form.optionD" /></el-form-item>
        <el-form-item label="正确答案">
          <el-select v-model="form.answer">
            <el-option v-for="o in ['A','B','C','D']" :key="o" :label="o" :value="o" />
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
import { getAdminQuestions, addQuestion, updateQuestion, deleteQuestion } from '../../api'
import { ElMessage, ElMessageBox } from 'element-plus'

const categories = ['抗战', '党史', '红色文化', '革命精神']
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const query = ref({})
const dialogVisible = ref(false)
const form = ref({})

async function load() {
  const res = await getAdminQuestions({ ...query.value, pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

function handleAdd() { form.value = {}; dialogVisible.value = true }
function handleEdit(row) { form.value = { ...row }; dialogVisible.value = true }
async function handleSave() {
  if (form.value.id) await updateQuestion(form.value)
  else await addQuestion(form.value)
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function handleDelete(id) {
  await ElMessageBox.confirm('确认删除？', '提示', { type: 'warning' })
  await deleteQuestion(id)
  ElMessage.success('删除成功')
  load()
}

onMounted(load)
</script>
