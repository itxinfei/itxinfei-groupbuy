<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：ACL 用户管理列表页
 */
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '@/stores'
import { API } from '@/api'
import type { FormInstance } from 'element-plus'

defineOptions({ name: 'AclUserList' })
const router = useRouter()
const userStore = useUserStore()

const listLoading = ref(false)
const tempSearchObj = reactive({ username: '' })
const selectedIds = ref<any[]>([])
const users = ref<any[]>([])
const page = ref(1)
const limit = ref(5)
const total = ref(0)
const user = ref<any>({})
const dialogUserVisible = ref(false)
const loading = ref(false)
const dialogRoleVisible = ref(false)
const allRoles = ref<any[]>([])
const userRoleIds = ref<any[]>([])
const isIndeterminate = ref(false)
const checkAll = ref(false)

const userFormRef = ref<FormInstance>()
const userRules = {
  username: [{ required: true, message: '用户名必须输入' }, { min: 4, message: '用户名不能小于4位' }],
  password: [{ required: true, validator: (_r: any, v: string, cb: any) => !v ? cb('密码必须输入') : v.length < 6 ? cb('密码不能小于6位') : cb() }]
}

async function getUsers(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const result = await API.user.getPageList(page.value, limit.value, tempSearchObj)
    users.value = result.data.records
    total.value = result.data.total - 1
    selectedIds.value = []
  } finally {
    listLoading.value = false
  }
}

function handleSizeChange(pageSize: number) {
  limit.value = pageSize
  getUsers()
}

function showAddUser() {
  user.value = {}
  dialogUserVisible.value = true
  nextTick(() => userFormRef.value?.clearValidate())
}

async function removeUser(id: number | string) {
  await API.user.removeById(id)
  ElMessage.success('删除成功')
  getUsers(users.value.length === 1 ? page.value - 1 : page.value)
}

async function revomveUsers() {
  try {
    await ElMessageBox.confirm('确定删除吗?', '', { type: 'warning' })
    await API.user.removeUsers(selectedIds.value)
    ElMessage.success('删除成功')
    getUsers()
  } catch {
    ElMessage.info('取消删除')
  }
}

function handleSelectionChange(selection: any[]) {
  selectedIds.value = selection.map((item: any) => item.id)
}

async function getRoles() {
  const result = await API.user.getRoles(user.value.id)
  allRoles.value = result.data.allRolesList
  userRoleIds.value = result.data.assignRoles.map((item: any) => item.id)
  checkAll.value = allRoles.value.length === result.data.assignRoles.length
  isIndeterminate.value = result.data.assignRoles.length > 0 && result.data.assignRoles.length < allRoles.value.length
}

function showAssignRole(u: any) {
  user.value = u
  dialogRoleVisible.value = true
  getRoles()
}

async function assignRole() {
  const userId = user.value.id
  const roleIds = userRoleIds.value.join(',')
  loading.value = true
  const result = await API.user.assignRoles(userId, roleIds)
  loading.value = false
  ElMessage.success(result.message || '分配角色成功')
  dialogRoleVisible.value = false
  allRoles.value = []
  userRoleIds.value = []
  isIndeterminate.value = false
  checkAll.value = false
  if (userStore.name === user.value.username) {
    window.location.reload()
  }
}

function resetRoleData() {
  dialogRoleVisible.value = false
  allRoles.value = []
  userRoleIds.value = []
  isIndeterminate.value = false
  checkAll.value = false
}

function handleCheckAllChange(value: boolean) {
  userRoleIds.value = value ? allRoles.value.map((item: any) => item.id) : []
  isIndeterminate.value = false
}

function handleCheckedChange() {
  checkAll.value = userRoleIds.value.length === allRoles.value.length && allRoles.value.length > 0
  isIndeterminate.value = userRoleIds.value.length > 0 && userRoleIds.value.length < allRoles.value.length
}

function cancel() {
  dialogUserVisible.value = false
  user.value = {}
}

async function addOrUpdate() {
  const valid = await userFormRef.value?.validate().catch(() => false)
  if (valid) {
    loading.value = true
    if (user.value.id) {
      await API.user.update(user.value)
    } else {
      await API.user.add(user.value)
    }
    loading.value = false
    ElMessage.success('保存成功!')
    getUsers(user.value.id ? page.value : 1)
    user.value = {}
    dialogUserVisible.value = false
  }
}

onMounted(getUsers)
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <div style="margin-top: 15px">
        <el-form :inline="true" size="small" label-width="140px">
          <el-form-item label="输入搜索：">
            <el-input v-model="tempSearchObj.username" placeholder="用户名" style="width: 203px" />
          </el-form-item>
          <el-button type="primary" @click="getUsers()">查询</el-button>
          <el-button @click="tempSearchObj.username = ''; getUsers(1)">清空</el-button>
        </el-form>
      </div>
    </el-card>
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="showAddUser">添 加</el-button>
      <el-button size="small" @click="revomveUsers()" :disabled="selectedIds.length === 0" style="margin: 0 10px">批量删除</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="users" stripe border style="width: 100%; margin-top: 10px" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column type="index" label="序号" width="80" align="center" />
      <el-table-column prop="username" label="用户名" width="120" />
      <el-table-column prop="name" label="用户名称" width="120" />
      <el-table-column prop="createTime" label="创建时间" width="180" />
      <el-table-column prop="updateTime" label="更新时间" width="180" />
      <el-table-column label="操作" width="220" align="center">
        <template #default="scope">
          <el-button type="primary" link @click="showAssignRole(scope.row)">分配角色</el-button>
          <el-button type="primary" link @click="user = { ...scope.row }; dialogUserVisible = true">修改</el-button>
          <el-button type="danger" link @click="removeUser(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 20px 0" layout="prev, pager, next, jumper, sizes, total" @current-change="getUsers" @size-change="handleSizeChange" />
    <el-dialog :title="user.id ? '修改用户' : '添加用户'" v-model="dialogUserVisible">
      <el-form ref="userFormRef" :model="user" :rules="userRules" label-width="120px">
        <el-form-item label="用户名" prop="username"><el-input v-model="user.username" /></el-form-item>
        <el-form-item label="用户名称"><el-input v-model="user.name" /></el-form-item>
        <el-form-item v-if="!user.id" label="用户密码" prop="password"><el-input v-model="user.password" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="cancel">取 消</el-button>
        <el-button :loading="loading" type="primary" @click="addOrUpdate">确 定</el-button>
      </template>
    </el-dialog>
    <el-dialog title="设置角色" v-model="dialogRoleVisible" :before-close="resetRoleData">
      <el-form label-width="80px">
        <el-form-item label="用户名"><el-input disabled :model-value="user.username" /></el-form-item>
        <el-form-item label="角色列表">
          <el-checkbox :indeterminate="isIndeterminate" v-model="checkAll" @change="handleCheckAllChange">全选</el-checkbox>
          <div style="margin: 15px 0"></div>
          <el-checkbox-group v-model="userRoleIds" @change="handleCheckedChange">
            <el-checkbox v-for="role in allRoles" :key="role.id" :label="role.id">{{ role.roleName }}</el-checkbox>
          </el-checkbox-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button :loading="loading" type="primary" @click="assignRole">保存</el-button>
        <el-button @click="resetRoleData">取消</el-button>
      </template>
    </el-dialog>
  </div>
</template>
