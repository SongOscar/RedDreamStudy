<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">操作日志</span></div>
      <el-table :data="logs" border stripe>
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="username" label="操作人" width="120" />
        <el-table-column prop="operation" label="操作" />
        <el-table-column prop="ip" label="IP地址" width="140" />
        <el-table-column prop="createTime" label="时间" width="180" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const logs = ref([
  { id: 1, username: 'admin', operation: '登录系统', ip: '192.168.1.100', createTime: '2026-06-16 09:00:00' },
  { id: 2, username: 'admin', operation: '新增场馆-韶山毛泽东故居', ip: '192.168.1.100', createTime: '2026-06-16 09:30:00' },
  { id: 3, username: 'admin', operation: '审核通过团队预约', ip: '192.168.1.100', createTime: '2026-06-16 10:15:00' }
])
</script>
