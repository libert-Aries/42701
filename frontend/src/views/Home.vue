<template>
  <div class="home-container">
    <el-header class="main-header">
      <div class="header-content">
        <div class="logo-section">
          <el-icon size="32" :color="'#409EFF'">
            <OfficeBuilding />
          </el-icon>
          <span class="system-name">实验室管理系统</span>
        </div>
        <div class="user-section">
          <el-dropdown @command="handleCommand">
            <span class="user-info">
              <el-avatar :size="36" :style="{ backgroundColor: '#409EFF' }">
                <el-icon :size="20">
                  <UserFilled />
                </el-icon>
              </el-avatar>
              <span class="username">{{ userInfo?.nickname || userInfo?.username }}</span>
              <el-icon class="dropdown-icon">
                <ArrowDown />
              </el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><User /></el-icon>
                  个人信息
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <el-icon><SwitchButton /></el-icon>
                  退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>
    </el-header>
    
    <el-main class="main-content">
      <el-card class="header-card">
        <h1 class="title">欢迎回来，{{ userInfo?.nickname || userInfo?.username }}</h1>
        <p class="subtitle">前后端联调测试页面</p>
      </el-card>

    <el-row :gutter="20">
      <el-col :span="12">
        <el-card class="test-card">
          <template #header>
            <span class="card-title">GET 请求测试</span>
          </template>
          
          <div class="test-item">
            <el-button type="primary" @click="testSystemInfo">测试系统信息接口</el-button>
            <el-button type="success" @click="testRedis">测试Redis连接</el-button>
          </div>

          <el-divider />

          <div class="test-item">
            <el-input v-model="helloName" placeholder="请输入姓名" style="width: 200px; margin-right: 10px;" />
            <el-button type="warning" @click="testHello">打招呼接口</el-button>
          </div>
        </el-card>
      </el-col>

      <el-col :span="12">
        <el-card class="test-card">
          <template #header>
            <span class="card-title">POST 请求测试</span>
          </template>
          
          <div class="test-item">
            <el-form :model="postData" label-width="80px">
              <el-form-item label="姓名">
                <el-input v-model="postData.name" placeholder="请输入姓名" />
              </el-form-item>
              <el-form-item label="年龄">
                <el-input-number v-model="postData.age" :min="1" :max="150" />
              </el-form-item>
              <el-form-item label="描述">
                <el-input v-model="postData.description" type="textarea" :rows="3" placeholder="请输入描述信息" />
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="testEcho">发送POST请求</el-button>
                <el-button @click="resetPostData">重置</el-button>
              </el-form-item>
            </el-form>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-card class="result-card">
      <template #header>
        <div style="display: flex; justify-content: space-between; align-items: center;">
          <span class="card-title">响应结果</span>
          <el-button size="small" @click="clearResult">清空</el-button>
        </div>
      </template>
      <div class="result-content">
        <pre v-if="responseResult">{{ responseResult }}</pre>
        <p v-else class="empty-tip">点击上方按钮测试接口，响应结果将显示在这里</p>
      </div>
    </el-card>
    </el-main>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getSystemInfo, testRedis as testRedisApi, sayHello, echoData } from '../api/test'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getUserInfo, clearStorage } from '../utils/storage'
import { 
  OfficeBuilding, 
  User, 
  UserFilled, 
  ArrowDown, 
  SwitchButton 
} from '@element-plus/icons-vue'

const router = useRouter()
const helloName = ref('')
const responseResult = ref('')
const userInfo = ref(null)

const postData = reactive({
  name: '',
  age: 18,
  description: ''
})

onMounted(() => {
  const info = getUserInfo()
  if (info) {
    userInfo.value = info
  }
})

const handleCommand = (command) => {
  if (command === 'logout') {
    ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      clearStorage()
      ElMessage.success('已退出登录')
      router.push('/login')
    }).catch(() => {
      // 用户取消
    })
  } else if (command === 'profile') {
    ElMessage.info('个人信息功能开发中')
  }
}

const formatResult = (data) => {
  return JSON.stringify(data, null, 2)
}

const testSystemInfo = async () => {
  try {
    const res = await getSystemInfo()
    responseResult.value = formatResult(res)
    ElMessage.success('系统信息接口测试成功')
  } catch (error) {
    responseResult.value = '请求失败: ' + error.message
    ElMessage.error('系统信息接口测试失败')
  }
}

const testRedis = async () => {
  try {
    const res = await testRedisApi()
    responseResult.value = formatResult(res)
    ElMessage.success('Redis测试接口测试成功')
  } catch (error) {
    responseResult.value = '请求失败: ' + error.message
    ElMessage.error('Redis测试接口测试失败')
  }
}

const testHello = async () => {
  if (!helloName.value) {
    ElMessage.warning('请输入姓名')
    return
  }
  try {
    const res = await sayHello(helloName.value)
    responseResult.value = formatResult(res)
    ElMessage.success('打招呼接口测试成功')
  } catch (error) {
    responseResult.value = '请求失败: ' + error.message
    ElMessage.error('打招呼接口测试失败')
  }
}

const testEcho = async () => {
  if (!postData.name) {
    ElMessage.warning('请输入姓名')
    return
  }
  try {
    const res = await echoData({ ...postData })
    responseResult.value = formatResult(res)
    ElMessage.success('POST接口测试成功')
  } catch (error) {
    responseResult.value = '请求失败: ' + error.message
    ElMessage.error('POST接口测试失败')
  }
}

const resetPostData = () => {
  postData.name = ''
  postData.age = 18
  postData.description = ''
}

const clearResult = () => {
  responseResult.value = ''
}
</script>

<style scoped>
.home-container {
  width: 100vw;
  height: 100vh;
  display: flex;
  flex-direction: column;
  background-color: #f5f7fa;
}

.main-header {
  height: 64px;
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 0 30px;
}

.header-content {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.logo-section {
  display: flex;
  align-items: center;
  gap: 12px;
}

.system-name {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
}

.user-section {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 10px;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 8px;
  transition: background-color 0.3s;
}

.user-info:hover {
  background-color: #f5f7fa;
}

.username {
  font-size: 14px;
  color: #606266;
  max-width: 100px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.dropdown-icon {
  color: #909399;
  font-size: 12px;
}

.main-content {
  flex: 1;
  overflow-y: auto;
  padding: 20px;
}

.header-card {
  margin-bottom: 20px;
  text-align: center;
  background: linear-gradient(135deg, #4f46e5 0%, #7c3aed 100%);
  color: #fff;
  border: none;
}

.header-card :deep(.el-card__body) {
  padding: 30px 20px;
}

.header-card .title {
  font-size: 28px;
  color: #fff;
  margin-bottom: 10px;
}

.header-card .subtitle {
  font-size: 14px;
  color: rgba(255, 255, 255, 0.8);
}

.test-card {
  margin-bottom: 20px;
}

.card-title {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

.test-item {
  margin-bottom: 15px;
}

.result-card {
  margin-top: 20px;
}

.result-content {
  min-height: 200px;
  background-color: #f5f7fa;
  border-radius: 4px;
  padding: 15px;
}

.result-content pre {
  margin: 0;
  font-size: 14px;
  line-height: 1.6;
  color: #303133;
  white-space: pre-wrap;
  word-wrap: break-word;
}

.empty-tip {
  color: #909399;
  text-align: center;
  padding: 80px 0;
  margin: 0;
}
</style>
