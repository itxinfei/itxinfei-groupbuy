/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：应用入口，注册 Element Plus、Pinia、Router、全局 API
 */
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

import 'normalize.css/normalize.css'
import '@/styles/index.scss'

import App from './App.vue'
import router from './router'
import { setupPermission } from './permission'

import * as API from '@/api'
import { hasBtnPermission } from '@/utils/btn-permission'

import '@/icons' // svg icon

const app = createApp(App)
const pinia = createPinia()

app.use(pinia)
app.use(router)
app.use(ElementPlus)

// 注册所有 Element Plus 图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

// 全局属性：$API 命名空间、$hasBP 按钮权限判断
app.config.globalProperties.$API = API
app.config.globalProperties.$hasBP = hasBtnPermission

// Element Plus 消息提示：通过 globalProperties 注入 ElMessage / ElMessageBox
import { ElMessage, ElMessageBox } from 'element-plus'
app.config.globalProperties.$message = ElMessage
app.config.globalProperties.$confirm = ElMessageBox.confirm
app.config.globalProperties.$notify = ElMessageBox.alert

setupPermission(router)

app.mount('#app')
