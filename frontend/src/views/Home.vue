<template>
  <div class="home-container">
    <el-card class="header-card">
      <h1 class="title">实验室管理系统</h1>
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
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { getSystemInfo, testRedis as testRedisApi, sayHello, echoData } from '../api/test'
import { ElMessage } from 'element-plus'

const helloName = ref('')
const responseResult = ref('')

const postData = reactive({
  name: '',
  age: 18,
  description: ''
})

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
  padding: 20px;
  max-width: 1400px;
  margin: 0 auto;
}

.header-card {
  margin-bottom: 20px;
  text-align: center;
}

.title {
  font-size: 32px;
  color: #303133;
  margin-bottom: 10px;
}

.subtitle {
  font-size: 16px;
  color: #909399;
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
