<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">系统配置</span></div>
      <el-form label-width="140px">
        <el-form-item label="系统名称"><el-input value="薪火赓续·红色初心筑梦研学推荐系统" disabled /></el-form-item>
        <el-form-item label="后端服务地址"><el-input value="http://localhost:8080" /></el-form-item>
        <el-form-item label="网页标题"><el-input value="红色研学管理后台" /></el-form-item>
        <el-form-item label="每页默认条数"><el-input-number :min="5" :max="100" :model-value="10" /></el-form-item>
        <el-form-item><el-button type="primary">保存配置</el-button></el-form-item>
      </el-form>
    </el-card>
  </div>
</template>
