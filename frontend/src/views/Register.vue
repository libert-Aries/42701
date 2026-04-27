<template>
  <div class="register-container">
    <div class="register-wrapper">
      <div class="register-left">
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
          <h2>创建新账户</h2>
          <p>加入我们，开始高效管理实验室</p>
        </div>
        <div class="features">
          <div class="feature-item">
            <el-icon size="24" :color="'#409EFF'">
              <UserFilled />
            </el-icon>
            <span>轻松注册</span>
          </div>
          <div class="feature-item">
            <el-icon size="24" :color="'#67C23A'">
              <ShieldCheck />
            </el-icon>
            <span>信息安全</span>
          </div>
          <div class="feature-item">
            <el-icon size="24" :color="'#E6A23C'">
              <Service />
            </el-icon>
            <span>优质服务</span>
          </div>
        </div>
      </div>
      
      <div class="register-right">
        <div class="register-form-wrapper">
          <div class="form-header">
            <h2>用户注册</h2>
            <p>请填写以下信息完成注册</p>
          </div>
          
          <el-form
            ref="registerFormRef"
            :model="registerForm"
            :rules="registerRules"
            class="register-form"
            label-position="top"
          >
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="用户名" prop="username">
                  <el-input
                    v-model="registerForm.username"
                    placeholder="请输入用户名"
                    size="large"
                    prefix-icon="User"
                  />
                </el-form-item>
              </el-col>
            </el-row>
            
            <el-row :gutter="20">
              <el-col :span="24">
                <el-form-item label="昵称" prop="nickname">
                  <el-input
                    v-model="registerForm.nickname"
                    placeholder="请输入昵称（可选）"
                    size="large"
                    prefix-icon="UserFilled"
                  />
                </el-form-item>
              </el-col>
            </el-row>
            
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="密码" prop="password">
                  <el-input
                    v-model="registerForm.password"
                    type="password"
                    placeholder="请输入密码"
                    size="large"
                    prefix-icon="Lock"
                    show-password
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="确认密码" prop="confirmPassword">
                  <el-input
                    v-model="registerForm.confirmPassword"
                    type="password"
                    placeholder="请再次输入密码"
                    size="large"
                    prefix-icon="Lock"
                    show-password
                    @keyup.enter="handleRegister"
                  />
                </el-form-item>
              </el-col>
            </el-row>
            
            <el-row :gutter="20">
              <el-col :span="12">
                <el-form-item label="邮箱" prop="email">
                  <el-input
                    v-model="registerForm.email"
                    placeholder="请输入邮箱（可选）"
                    size="large"
                    prefix-icon="Message"
                  />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="手机号" prop="phone">
                  <el-input
                    v-model="registerForm.phone"
                    placeholder="请输入手机号（可选）"
                    size="large"
                    prefix-icon="Phone"
                  />
                </el-form-item>
              </el-col>
            </el-row>
            
            <el-form-item>
              <el-button
                type="primary"
                size="large"
                :loading="loading"
                class="register-btn"
                @click="handleRegister"
              >
                {{ loading ? '注册中...' : '注 册' }}
              </el-button>
            </el-form-item>
          </el-form>
          
          <div class="form-footer">
            <span>已有账户？</span>
            <span class="login-link" @click="goToLogin">立即登录</span>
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
import { register } from '../api/user'
import { 
  User, 
  Lock, 
  UserFilled, 
  Message, 
  Phone, 
  OfficeBuilding, 
  ShieldCheck, 
  Service 
} from '@element-plus/icons-vue'

const router = useRouter()
const registerFormRef = ref(null)
const loading = ref(false)

const validateConfirmPassword = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('请再次输入密码'))
  } else if (value !== registerForm.password) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

const validateEmail = (rule, value, callback) => {
  if (value && !/^[\w-]+(\.[\w-]+)*@[\w-]+(\.[\w-]+)+$/.test(value)) {
    callback(new Error('请输入正确的邮箱格式'))
  } else {
    callback()
  }
}

const validatePhone = (rule, value, callback) => {
  if (value && !/^1[3-9]\d{9}$/.test(value)) {
    callback(new Error('请输入正确的手机号格式'))
  } else {
    callback()
  }
}

const registerForm = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  nickname: '',
  email: '',
  phone: ''
})

const registerRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 2, max: 20, message: '用户名长度在 2 到 20 个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在 6 到 20 个字符', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, validator: validateConfirmPassword, trigger: 'blur' }
  ],
  email: [
    { validator: validateEmail, trigger: 'blur' }
  ],
  phone: [
    { validator: validatePhone, trigger: 'blur' }
  ]
}

const handleRegister = async () => {
  if (!registerFormRef.value) return
  
  await registerFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        await register(registerForm)
        ElMessage.success('注册成功，请登录')
        router.push('/login')
      } catch (error) {
        console.error('注册失败:', error)
      } finally {
        loading.value = false
      }
    }
  })
}

const goToLogin = () => {
  console.log('点击立即登录，准备跳转到登录页面')
  if (registerFormRef.value) {
    registerFormRef.value.clearValidate()
  }
  router.push('/login').catch(err => {
    console.error('路由跳转失败:', err)
    ElMessage.error('页面跳转失败，请刷新重试')
  })
}
</script>

<style scoped>
.register-container {
  width: 100vw;
  height: 100vh;
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
}

.register-wrapper {
  width: 950px;
  height: 700px;
  background: #fff;
  border-radius: 20px;
  box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.25);
  display: flex;
  overflow: hidden;
}

.register-left {
  width: 380px;
  background: linear-gradient(135deg, #ec4899 0%, #f43f5e 100%);
  padding: 50px 30px;
  display: flex;
  flex-direction: column;
  color: #fff;
}

.logo-section {
  text-align: center;
  margin-bottom: 40px;
}

.logo-icon {
  width: 100px;
  height: 100px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  backdrop-filter: blur(10px);
}

.system-title {
  font-size: 24px;
  font-weight: 700;
  margin: 0 0 8px 0;
  letter-spacing: 2px;
}

.system-subtitle {
  font-size: 12px;
  opacity: 0.8;
  margin: 0;
  letter-spacing: 1px;
}

.welcome-section {
  text-align: center;
  margin-bottom: 40px;
}

.welcome-section h2 {
  font-size: 22px;
  margin: 0 0 10px 0;
}

.welcome-section p {
  font-size: 13px;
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

.register-right {
  flex: 1;
  padding: 40px 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow-y: auto;
}

.register-form-wrapper {
  width: 100%;
  max-width: 420px;
}

.form-header {
  text-align: center;
  margin-bottom: 30px;
}

.form-header h2 {
  font-size: 26px;
  font-weight: 600;
  color: #303133;
  margin: 0 0 8px 0;
}

.form-header p {
  font-size: 14px;
  color: #909399;
  margin: 0;
}

.register-form {
  width: 100%;
}

.register-form :deep(.el-form-item__label) {
  font-weight: 500;
  color: #606266;
  padding-bottom: 5px;
}

.register-form :deep(.el-input__wrapper) {
  padding: 0 15px;
  box-shadow: none;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  transition: all 0.3s;
}

.register-form :deep(.el-input__wrapper:hover) {
  border-color: #ec4899;
}

.register-form :deep(.el-input__wrapper.is-focus) {
  border-color: #ec4899;
  box-shadow: 0 0 0 2px rgba(236, 72, 153, 0.2);
}

.register-btn {
  width: 100%;
  height: 48px;
  font-size: 16px;
  font-weight: 500;
  border-radius: 8px;
  background: linear-gradient(135deg, #ec4899 0%, #f43f5e 100%);
  border: none;
  margin-top: 10px;
}

.register-btn:hover {
  background: linear-gradient(135deg, #db2777 0%, #e11d48 100%);
}

.form-footer {
  text-align: center;
  margin-top: 25px;
  font-size: 14px;
  color: #606266;
}

.login-link {
  color: #ec4899;
  text-decoration: none;
  font-weight: 500;
  margin-left: 5px;
  cursor: pointer;
}

.login-link:hover {
  text-decoration: underline;
}
</style>
