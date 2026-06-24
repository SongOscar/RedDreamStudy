<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">敏感词管理</span></div>
      <el-alert type="warning" :closable="false" show-icon
        title="敏感词库管理 - 系统内置红色思政内容违规词库，自动过滤歪曲革命历史、违规思政言论" />
      <el-input v-model="words" type="textarea" :rows="10" placeholder="每行一个敏感词" style="margin-top:16px" />
      <el-button type="primary" style="margin-top:16px" @click="handleSave">保存词库</el-button>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const words = ref('反动宣传\n历史虚无主义\n歪曲党史\n抹黑英雄\n泄露国家秘密\n破坏民族团结')

function handleSave() {
  localStorage.setItem('sensitive_words', words.value)
  ElMessage.success('词库已保存')
}
</script>
