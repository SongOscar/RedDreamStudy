<template>
  <div class="login-wrapper">
    <!-- Decorative bg -->
    <div class="bg-decoration">
      <div class="circle circle-1"></div>
      <div class="circle circle-2"></div>
      <div class="circle circle-3"></div>
    </div>

    <div class="login-card">
      <div class="card-header">
        <div class="brand-icon">🔥</div>
        <h1>薪火赓续</h1>
        <p>红色初心筑梦 · 研学推荐系统管理后台</p>
      </div>

      <el-form :model="form" :rules="rules" ref="formRef" @submit.prevent="handleLogin">
        <el-form-item prop="username">
          <el-input
            v-model="form.username"
            placeholder="请输入用户名"
            :prefix-icon="User"
            size="large"
            class="login-input"
          />
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            v-model="form.password"
            type="password"
            placeholder="请输入密码"
            :prefix-icon="Lock"
            show-password
            size="large"
            class="login-input"
          />
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            :loading="loading"
            native-type="submit"
            size="large"
            class="login-btn"
          >
            {{ loading ? '登录中...' : '登 录' }}
          </el-button>
        </el-form-item>
      </el-form>

      <div class="card-footer">
        <span>管理员专用通道</span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'

const router = useRouter()
const userStore = useUserStore()
const loading = ref(false)
const formRef = ref(null)

const form = reactive({ username: 'admin', password: 'admin123' })
const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

async function handleLogin() {
  await formRef.value.validate()
  loading.value = true
  try {
    await userStore.loginAction(form)
    ElMessage.success('登录成功')
    router.push('/')
  } catch {
    ElMessage.error('用户名或密码错误')
  } finally { loading.value = false }
}
</script>

<style scoped>
.login-wrapper {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #8E0000 0%, #B71C1C 30%, #C62828 60%, #D32F2F 100%);
  position: relative;
  overflow: hidden;
}

/* Decorative circles */
.bg-decoration { position: absolute; inset: 0; overflow: hidden; }
.circle {
  position: absolute;
  border-radius: 50%;
  opacity: 0.08;
  background: #fff;
}
.circle-1 { width: 600px; height: 600px; top: -200px; right: -150px; }
.circle-2 { width: 400px; height: 400px; bottom: -100px; left: -100px; }
.circle-3 { width: 200px; height: 200px; top: 40%; left: 60%; }

.login-card {
  background: #fff;
  padding: 48px 44px 40px;
  border-radius: 20px;
  width: 440px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.35);
  position: relative;
  z-index: 1;
  animation: cardIn 0.5s ease;
}
@keyframes cardIn {
  from { opacity: 0; transform: translateY(20px); }
  to { opacity: 1; transform: translateY(0); }
}

.card-header { text-align: center; margin-bottom: 36px; }
.brand-icon { font-size: 40px; margin-bottom: 8px; }
.card-header h1 {
  font-size: 28px;
  font-weight: 700;
  color: #B71C1C;
  margin: 0 0 6px;
  letter-spacing: 2px;
}
.card-header p {
  color: #999;
  font-size: 13px;
  margin: 0;
}

.login-input :deep(.el-input__wrapper) {
  box-shadow: 0 0 0 1px #E8D0D0;
  border-radius: 10px;
  padding: 4px 12px;
  transition: all 0.3s;
}
.login-input :deep(.el-input__wrapper:hover) {
  box-shadow: 0 0 0 1px #EF5350;
}
.login-input :deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 1px #C62828, 0 0 0 3px rgba(198, 40, 40, 0.1);
}

.login-btn {
  width: 100%;
  height: 48px;
  font-size: 17px;
  font-weight: 600;
  letter-spacing: 8px;
  border-radius: 10px;
  background: linear-gradient(135deg, #C62828, #D32F2F);
  border: none;
  transition: all 0.3s;
  margin-top: 8px;
}
.login-btn:hover {
  background: linear-gradient(135deg, #B71C1C, #C62828);
  transform: translateY(-1px);
  box-shadow: 0 6px 20px rgba(198, 40, 40, 0.35);
}

.card-footer {
  text-align: center;
  margin-top: 24px;
  font-size: 12px;
  color: #ccc;
}
</style>
