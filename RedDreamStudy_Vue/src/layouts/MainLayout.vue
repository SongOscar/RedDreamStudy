<template>
  <el-container class="layout">
    <!-- Sidebar -->
    <el-aside width="240px" class="aside">
      <div class="logo-area">
        <div class="logo-icon">🔥</div>
        <div class="logo-text">
          <div class="logo-main">薪火赓续</div>
          <div class="logo-sub">红色初心筑梦</div>
        </div>
      </div>
      <el-menu
        :default-active="route.path"
        router
        background-color="transparent"
        text-color="var(--color-sidebar-text)"
        active-text-color="var(--color-sidebar-text-active)"
        class="sidebar-menu"
      >
        <el-menu-item index="/dashboard">
          <el-icon><HomeFilled /></el-icon>
          <span>数据大屏</span>
        </el-menu-item>

        <el-sub-menu index="system">
          <template #title>
            <el-icon><Setting /></el-icon>
            <span>系统管理</span>
          </template>
          <el-menu-item index="/system/users">用户管理</el-menu-item>
          <el-menu-item index="/system/roles">角色权限</el-menu-item>
          <el-menu-item index="/system/certificates">证书管理</el-menu-item>
        </el-sub-menu>

        <el-sub-menu index="content">
          <template #title>
            <el-icon><Document /></el-icon>
            <span>内容管理</span>
          </template>
          <el-menu-item index="/content/sites">场馆管理</el-menu-item>
          <el-menu-item index="/content/history">党史知识</el-menu-item>
          <el-menu-item index="/content/routes">研学路线</el-menu-item>
          <el-menu-item index="/content/diaries">感悟审核</el-menu-item>
          <el-menu-item index="/content/comments">评论管理</el-menu-item>
          <el-menu-item index="/content/quiz">答题管理</el-menu-item>
          <el-menu-item index="/content/creatives">创意作品</el-menu-item>
          <el-menu-item index="/content/banners">轮播管理</el-menu-item>
          <el-menu-item index="/content/bulletins">公告管理</el-menu-item>
        </el-sub-menu>

        <el-sub-menu index="order">
          <template #title>
            <el-icon><Tickets /></el-icon>
            <span>预约报备</span>
          </template>
          <el-menu-item index="/order/applies">团队审核</el-menu-item>
          <el-menu-item index="/order/list">订单管理</el-menu-item>
          <el-menu-item index="/order/verify">现场核销</el-menu-item>
        </el-sub-menu>

        <el-sub-menu index="data">
          <template #title>
            <el-icon><DataAnalysis /></el-icon>
            <span>数据统计</span>
          </template>
          <el-menu-item index="/data/screen">研学数据大屏</el-menu-item>
          <el-menu-item index="/data/logs">操作日志</el-menu-item>
          <el-menu-item index="/data/checkins">签到记录</el-menu-item>
          <el-menu-item index="/data/notifications">通知管理</el-menu-item>
          <el-menu-item index="/data/behaviors">用户行为</el-menu-item>
          <el-menu-item index="/data/collects">用户收藏</el-menu-item>
        </el-sub-menu>

        <el-sub-menu index="ops">
          <template #title>
            <el-icon><Tools /></el-icon>
            <span>运维管理</span>
          </template>
          <el-menu-item index="/ops/sensitive">敏感词管理</el-menu-item>
          <el-menu-item index="/ops/config">系统配置</el-menu-item>
          <el-menu-item index="/ops/weights">推荐权重</el-menu-item>
        </el-sub-menu>
      </el-menu>

      <div class="aside-footer">
        <span>RedDreamStudy v1.0</span>
      </div>
    </el-aside>

    <!-- Main Area -->
    <el-container class="main-area">
      <el-header class="header">
        <div class="header-left">
          <span class="breadcrumb">{{ route.meta.title }}</span>
        </div>
        <div class="header-right">
          <el-badge :value="3" :max="99" class="notice-badge">
            <el-icon :size="20"><Bell /></el-icon>
          </el-badge>
          <el-dropdown @command="handleCommand" trigger="click">
            <span class="user-info">
              <el-avatar :size="32" style="background: linear-gradient(135deg, #C62828, #EF5350);">
                {{ (userStore.userInfo?.nickname || '管').charAt(0) }}
              </el-avatar>
              <span class="user-name">{{ userStore.userInfo?.nickname || '管理员' }}</span>
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><User /></el-icon>个人信息
                </el-dropdown-item>
                <el-dropdown-item command="logout" divided>
                  <el-icon><SwitchButton /></el-icon>退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-main class="main-content">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '../stores/user'
import {
  HomeFilled, Setting, Document, Tickets, DataAnalysis, Tools,
  Bell, ArrowDown, User, SwitchButton
} from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

function handleCommand(cmd) {
  if (cmd === 'logout') {
    userStore.logout()
    router.push('/login')
  }
}
</script>

<style scoped>
.layout { height: 100vh; overflow: hidden; }

/* Sidebar */
.aside {
  background: linear-gradient(180deg, #1A0A0A 0%, #2D0F0F 100%);
  display: flex;
  flex-direction: column;
  overflow: hidden;
  border-right: 1px solid rgba(198, 40, 40, 0.1);
}

.logo-area {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 20px 20px 16px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.06);
}
.logo-icon { font-size: 28px; filter: drop-shadow(0 2px 4px rgba(198, 40, 40, 0.4)); }
.logo-main {
  font-size: 17px;
  font-weight: 700;
  color: #fff;
  letter-spacing: 1px;
}
.logo-sub {
  font-size: 11px;
  color: rgba(255, 255, 255, 0.45);
  margin-top: 2px;
  letter-spacing: 0.5px;
}

.sidebar-menu {
  flex: 1;
  overflow-y: auto;
  overflow-x: hidden;
  border-right: none;
  padding: 8px 0;
}
.sidebar-menu :deep(.el-menu-item),
.sidebar-menu :deep(.el-sub-menu__title) {
  height: 48px;
  line-height: 48px;
  margin: 2px 8px;
  border-radius: 8px;
  transition: all var(--transition-fast);
}
.sidebar-menu :deep(.el-menu-item:hover),
.sidebar-menu :deep(.el-sub-menu__title:hover) {
  background: var(--color-sidebar-hover) !important;
}
.sidebar-menu :deep(.el-menu-item.is-active) {
  background: linear-gradient(135deg, #C62828, #B71C1C) !important;
  color: #fff !important;
  box-shadow: 0 2px 8px rgba(198, 40, 40, 0.3);
}
.sidebar-menu :deep(.el-sub-menu .el-menu) {
  background: rgba(0, 0, 0, 0.2);
}
.sidebar-menu :deep(.el-sub-menu .el-menu-item) {
  padding-left: 56px !important;
  height: 42px;
  line-height: 42px;
  font-size: 13px;
}

.aside-footer {
  padding: 12px 20px;
  font-size: 11px;
  color: rgba(255, 255, 255, 0.25);
  border-top: 1px solid rgba(255, 255, 255, 0.04);
  text-align: center;
}

/* Header */
.main-area { flex-direction: column; }
.header {
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  height: 56px;
  box-shadow: 0 1px 4px rgba(198, 40, 40, 0.06);
  z-index: 10;
}
.header-left { display: flex; align-items: center; }
.breadcrumb {
  font-size: 16px;
  font-weight: 600;
  color: var(--color-text-primary);
}
.header-right { display: flex; align-items: center; gap: 20px; }
.notice-badge { cursor: pointer; color: var(--color-text-secondary); }
.notice-badge:hover { color: var(--color-primary); }
.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 4px 8px;
  border-radius: 8px;
  transition: background var(--transition-fast);
}
.user-info:hover { background: var(--color-bg-hover); }
.user-name { font-size: 14px; color: var(--color-text-primary); }

/* Main Content */
.main-content {
  background: var(--color-bg-page);
  padding: 20px 24px;
  overflow-y: auto;
  min-height: 0;
}
</style>
