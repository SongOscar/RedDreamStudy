<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">用户行为记录</span></div>
      <el-form :inline="true">
        <el-form-item label="用户ID"><el-input v-model="query.userId" placeholder="请输入" /></el-form-item>
        <el-form-item label="场馆ID"><el-input v-model="query.siteId" placeholder="请输入" /></el-form-item>
        <el-form-item label="行为类型">
          <el-select v-model="query.behaviorType" clearable placeholder="全部">
            <el-option v-for="b in behaviorTypes" :key="b.value" :label="b.label" :value="b.value" />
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
        <el-table-column prop="behaviorType" label="行为类型" width="100">
          <template #default="{ row }">
            <el-tag>{{ behaviorTypes.find(b => b.value === row.behaviorType)?.label || row.behaviorType }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="score" label="得分" width="80" />
        <el-table-column prop="createTime" label="时间" width="160" />
      </el-table>
      <el-pagination v-model:current-page="pageNum" :total="total" :page-size="pageSize" @current-change="load" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getUserBehaviorList } from '../../api'

const behaviorTypes = [
  { value: 'VIEW', label: '浏览' },
  { value: 'BOOKMARK', label: '收藏' },
  { value: 'VISIT', label: '参访' },
  { value: 'READ', label: '阅读' }
]
const list = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const query = ref({})

async function load() {
  const res = await getUserBehaviorList({ ...query.value, pageNum: pageNum.value, pageSize: pageSize.value })
  list.value = res.data.rows
  total.value = res.data.total
}

onMounted(load)
</script>
