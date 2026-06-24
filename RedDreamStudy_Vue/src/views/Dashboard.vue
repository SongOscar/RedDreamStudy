<template>
  <div class="page-container">
    <!-- Stats Cards -->
    <el-row :gutter="24" class="stats-row">
      <el-col :xs="12" :sm="6" v-for="(s, idx) in stats" :key="s.label">
        <div class="stat-card" :class="'stat-card-' + idx">
          <div class="stat-icon">{{ s.icon }}</div>
          <div class="stat-body">
            <div class="stat-value">
              <span ref="countRefs">{{ s.value }}</span>
            </div>
            <div class="stat-label">{{ s.label }}</div>
          </div>
          <div class="stat-bg-icon">{{ s.icon }}</div>
        </div>
      </el-col>
    </el-row>

    <!-- Quick Actions -->
    <el-row :gutter="24" style="margin-top: 24px;">
      <el-col :span="16">
        <el-card class="welcome-card">
          <template #header>
            <div class="card-header-custom">
              <span class="page-title">系统概览</span>
            </div>
          </template>
          <div class="welcome-body">
            <div class="welcome-text">
              <h3>欢迎使用薪火赓续管理后台</h3>
              <p>本系统为红色研学文旅综合管理平台，提供场馆管理、团队审核、订单管理、数据统计等全链路运维能力。</p>
              <div class="quick-links">
                <el-tag
                  v-for="link in quickLinks"
                  :key="link.path"
                  class="quick-link-tag"
                  @click="$router.push(link.path)"
                  effect="plain"
                  type="danger"
                >
                  {{ link.label }}
                </el-tag>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="system-card">
          <template #header>
            <div class="card-header-custom">
              <span class="page-title">系统信息</span>
            </div>
          </template>
          <div class="system-info">
            <div class="info-item">
              <span class="info-label">系统版本</span>
              <span class="info-value">v1.0.0</span>
            </div>
            <div class="info-item">
              <span class="info-label">运行环境</span>
              <span class="info-value">Vue 3 + Element Plus</span>
            </div>
            <div class="info-item">
              <span class="info-label">后端框架</span>
              <span class="info-value">Spring Boot</span>
            </div>
            <div class="info-item">
              <span class="info-label">数据库</span>
              <span class="info-value">MySQL</span>
            </div>
            <div class="info-item">
              <span class="info-label">更新时间</span>
              <span class="info-value">2026-06-20</span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getDashboardStats } from '../api'

const stats = ref([
  { label: '用户总数', value: 0, icon: '👥' },
  { label: '场馆数量', value: 0, icon: '🏛' },
  { label: '订单总数', value: 0, icon: '📋' },
  { label: '团队申请', value: 0, icon: '🏢' }
])

const quickLinks = [
  { label: '场馆管理', path: '/content/sites' },
  { label: '订单管理', path: '/order/list' },
  { label: '团队审核', path: '/order/applies' },
  { label: '数据大屏', path: '/data/screen' }
]

onMounted(async () => {
  try {
    const res = await getDashboardStats()
    const d = res.data
    stats.value[0].value = d.userCount
    stats.value[1].value = d.siteCount
    stats.value[2].value = d.orderCount
    stats.value[3].value = d.applyCount
  } catch { /* ignore */ }
})
</script>

<style scoped>
.stats-row { margin-bottom: 8px; }

.stat-card {
  position: relative;
  background: #fff;
  border-radius: 14px;
  padding: 24px;
  display: flex;
  align-items: center;
  gap: 16px;
  cursor: pointer;
  transition: all 0.3s ease;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.04);
  border: 1px solid #f0e0e0;
}
.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 24px rgba(198, 40, 40, 0.12);
}
.stat-card-0 { border-left: 4px solid #C62828; }
.stat-card-1 { border-left: 4px solid #4CAF50; }
.stat-card-2 { border-left: 4px solid #FF9800; }
.stat-card-3 { border-left: 4px solid #2196F3; }

.stat-icon {
  width: 52px;
  height: 52px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 26px;
  flex-shrink: 0;
}
.stat-card-0 .stat-icon { background: #FFF0F0; }
.stat-card-1 .stat-icon { background: #E8F5E9; }
.stat-card-2 .stat-icon { background: #FFF3E0; }
.stat-card-3 .stat-icon { background: #E3F2FD; }

.stat-body { flex: 1; }
.stat-value {
  font-size: 34px;
  font-weight: 700;
  color: #1A1A1A;
  line-height: 1;
  margin-bottom: 6px;
}
.stat-label {
  font-size: 13px;
  color: #999;
}

.stat-bg-icon {
  position: absolute;
  right: -10px;
  bottom: -14px;
  font-size: 72px;
  opacity: 0.04;
  pointer-events: none;
}

.card-header-custom {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.page-title {
  font-size: 16px;
  font-weight: 700;
  color: var(--color-primary-dark);
  position: relative;
  padding-left: 14px;
}
.page-title::before {
  content: '';
  position: absolute;
  left: 0;
  top: 2px;
  bottom: 2px;
  width: 3px;
  background: var(--color-primary);
  border-radius: 2px;
}

.welcome-card { min-height: 240px; }
.welcome-body { padding: 4px 0; }
.welcome-text h3 {
  font-size: 18px;
  color: var(--color-primary-dark);
  margin: 0 0 8px;
}
.welcome-text p {
  font-size: 14px;
  color: #666;
  line-height: 1.8;
  margin: 0 0 20px;
}

.quick-links {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
}
.quick-link-tag {
  cursor: pointer;
  padding: 6px 14px;
  border-radius: 6px;
  transition: all 0.2s;
}
.quick-link-tag:hover {
  background: var(--color-primary);
  color: #fff;
  border-color: var(--color-primary);
}

.system-card { min-height: 240px; }
.system-info { padding: 4px 0; }
.info-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px dashed #f0e0e0;
}
.info-item:last-child { border-bottom: none; }
.info-label { font-size: 14px; color: #999; }
.info-value { font-size: 14px; color: #333; font-weight: 500; }
</style>
