<template>
  <div class="page-container">
    <el-card>
      <div class="page-header"><span class="page-title">角色权限</span></div>
      <el-alert type="info" :closable="false" show-icon title="五级权限说明">
        <template #default>
          <p>超级管理员：全平台权限</p>
          <p>场馆管理员：所属场馆信息编辑、预约审核、客流查看</p>
          <p>研学负责人：提交团队报备、查看审核进度</p>
          <p>党建负责人：提交党建预约、定制线路</p>
          <p>普通游客：浏览场馆、预约、打卡</p>
        </template>
      </el-alert>
      <el-table :data="roles" style="margin-top:16px" border>
        <el-table-column prop="name" label="角色名称" />
        <el-table-column prop="desc" label="权限说明" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
const roles = [
  { name: '超级管理员', desc: '全平台权限，账号配置、参数管控、数据总览' },
  { name: '场馆管理员', desc: '所属红色场馆信息编辑、预约审核、客流查看、现场核销' },
  { name: '研学负责人', desc: '提交学生团队研学报备、查看审核进度、管理队内人员' },
  { name: '党建负责人', desc: '提交单位党建团建预约、定制党建研学线路' },
  { name: '普通个人游客', desc: '浏览红色场馆、党史学习、个人预约、红色打卡' }
]
</script>
