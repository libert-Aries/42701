<template>
  <div class="login-container">
    <div class="login-wrapper">
      <div class="login-left">
        <div class="logo-section">
          <div class="logo-icon">
            <el-icon size="60" :color="'#fff'">
              <OfficeBuilding />
            </el-icon>
          </div>
          <h1 class="system-title">实验室管理系统</h1>
          <p class="system-subtitle">Laboratory Management System</p>
        </div>
        <div class="welcome-section">
          <h2>欢迎回来</h2>
          <p>登录您的账户开始使用系统</p>
        </div>
        <div class="features">
          <div class="feature-item">
            <el-icon size="24" :color="'#409EFF'">
              <Promotion />
            </el-icon>
            <span>高效便捷</span>
          </div>
          <div class="feature-item">
            <el-icon size="24" :color="'#67C23A'">
              <Lock />
            </el-icon>
            <span>安全可靠</span>
          </div>
          <div class="feature-item">
            <el-icon size="24" :color="'#E6A23C'">
              <Cpu />
            </el-icon>
            <span>智能管理</span>
          </div>
        </div>
      </div>
      
      <div class="login-right">
        <div class="login-form-wrapper">
          <div class="form-header">
            <h2>用户登录</h2>
            <p>请输入您的账户信息</p>
          </div>
          
          <el-form
            ref="loginFormRef"
            :model="loginForm"
            :rules="loginRules"
            class="login-form"
          >
            <el-form-item prop="username">
              <el-input
                v-model="loginForm.username"
                placeholder="请输入用户名"
                size="large"
                prefix-icon="User"
              />
            </el-form-item>
            
            <el-form-item prop="password">
              <el-input
                v-model="loginForm.password"
                type="password"
                placeholder="请输入密码"
                size="large"
                prefix-icon="Lock"
                show-password
                @keyup.enter="handleLogin"
              />
            </el-form-item>
            
            <el-form-item>
              <el-button
                type="primary"
                size="large"
                :loading="loading"
                class="login-btn"
                @click="handleLogin"
              >
                {{ loading ? '登录中...' : '登 录' }}
              </el-button>
            </el-form-item>
          </el-form>
          
          <div class="form-footer">
            <span>还没有账户？</span>
            <span class="register-link" @click="goToRegister">立即注册</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login } from '../api/user'
import { setToken, setUserInfo, clearStorage } from '../utils/storage'
import { User, Lock, OfficeBuilding, Promotion, Cpu } from '@element-plus/icons-vue'

const router = useRouter()
const loginFormRef = ref(null)
const loading = ref(false)

const loginForm = reactive({
  username: '',
  password: ''
})

const loginRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 2, max: 20, message: '用户名长度在 2 到 20 个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在 6 到 20 个字符', trigger: 'blur' }
  ]
}

const handleLogin = async () => {
  if (!loginFormRef.value) return
  
  await loginFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const res = await login(loginForm)
        setToken(res.data.token)
        setUserInfo(res.data.userInfo)
        ElMessage.success('登录成功')
        router.push('/')
      } catch (error) {
        console.error('登录失败:', error)
        // 错误已经在request拦截器中提示了，这里不需要再提示
      } finally {
        loading.value = false
      }
    }
  })
}

const goToRegister = () => {
  console.log('点击立即注册，准备跳转到注册页面')
  if (loginFormRef.value) {
    loginFormRef.value.clearValidate()
  }
  clearStorage()
  console.log('已清除登录状态，准备跳转到注册页面')
  router.push('/register').catch(err => {
    console.error('路由跳转失败:', err)
    ElMessage.error('页面跳转失败，请刷新重试')
  })
}
</script>

<style scoped>
.login-container {
  width: 100vw;
  height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

.login-wrapper {
  width: 900px;
  height: 600px;
  background: #fff;
  border-radius: 20px;
  box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.25);
  display: flex;
  overflow: hidden;
}

.login-left {
  width: 400px;
  background: linear-gradient(135deg, #4f46e5 0%, #7c3aed 100%);
  padding: 50px 40px;
  display: flex;
  flex-direction: column;
  color: #fff;
}

.logo-section {
  text-align: center;
  margin-bottom: 40px;
}

.logo-icon {
  width: 120px;
  height: 120px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  backdrop-filter: blur(10px);
}

.system-title {
  font-size: 28px;
  font-weight: 700;
  margin: 0 0 10px 0;
  letter-spacing: 2px;
}

.system-subtitle {
  font-size: 14px;
  opacity: 0.8;
  margin: 0;
  letter-spacing: 1px;
}

.welcome-section {
  text-align: center;
  margin-bottom: 40px;
}

.welcome-section h2 {
  font-size: 24px;
  margin: 0 0 10px 0;
}

.welcome-section p {
  font-size: 14px;
  opacity: 0.8;
  margin: 0;
}

.features {
  display: flex;
  justify-content: space-around;
  margin-top: auto;
}

.feature-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.feature-item span {
  font-size: 12px;
  opacity: 0.9;
}

.login-right {
  flex: 1;
  padding: 60px 50px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.login-form-wrapper {
  width: 100%;
  max-width: 320px;
}

.form-header {
  text-align: center;
  margin-bottom: 40px;
}

.form-header h2 {
  font-size: 28px;
  font-weight: 600;
  color: #303133;
  margin: 0 0 10px 0;
}

.form-header p {
  font-size: 14px;
  color: #909399;
  margin: 0;
}

.login-form {
  width: 100%;
}

.login-form :deep(.el-input__wrapper) {
  padding: 0 15px;
  box-shadow: none;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  transition: all 0.3s;
}

.login-form :deep(.el-input__wrapper:hover) {
  border-color: #409eff;
}

.login-form :deep(.el-input__wrapper.is-focus) {
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

.login-btn {
  width: 100%;
  height: 48px;
  font-size: 16px;
  font-weight: 500;
  border-radius: 8px;
  background: linear-gradient(135deg, #4f46e5 0%, #7c3aed 100%);
  border: none;
}

.login-btn:hover {
  background: linear-gradient(135deg, #4338ca 0%, #6d28d9 100%);
}

.form-footer {
  text-align: center;
  margin-top: 30px;
  font-size: 14px;
  color: #606266;
}

.register-link {
  color: #409eff;
  text-decoration: none;
  font-weight: 500;
  margin-left: 5px;
  cursor: pointer;
}

.register-link:hover {
  text-decoration: underline;
}
</style>
