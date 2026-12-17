<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：ACL 角色管理列表页
 */
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { API } from '@/api'

defineOptions({ name: 'RoleList' })
const router = useRouter()

const listLoading = ref(true)
const roles = ref<any[]>([])
const total = ref(0)
const page = ref(1)
const limit = ref(5)
const tempSearchObj = reactive({ roleName: '' })
const searchObj = reactive({ roleName: '' })
const selectedRoles = ref<any[]>([])

function cancelEdit(role: any) {
  role.roleName = role.originRoleName
  role.edit = false
  ElMessage.warning('取消角色修改')
}

async function updateRole(role: any) {
  await API.role.updateById({ id: role.id, roleName: role.roleName })
  ElMessage.success(role.message || '更新角色成功!')
  getRoles(page.value)
}

function handleSizeChange(pageSize: number) {
  limit.value = pageSize
  getRoles()
}

async function addRole() {
  try {
    const { value } = await ElMessageBox.prompt('请输入新名称', '添加角色', {
      confirmButtonText: '确定',
      cancelButtonText: '取消'
    })
    await API.role.save({ roleName: value })
    ElMessage.success('添加角色成功')
    getRoles()
  } catch {
    ElMessage.warning('取消添加')
  }
}

async function getRoles(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const result = await API.role.getPageList(page.value, limit.value, searchObj)
    roles.value = result.data.records.map((item: any) => {
      item.edit = false
      item.originRoleName = item.roleName
      return item
    })
    total.value = result.data.total
  } finally {
    listLoading.value = false
  }
}

function search() {
  Object.assign(searchObj, tempSearchObj)
  getRoles()
}

function resetSearch() {
  tempSearchObj.roleName = ''
  searchObj.roleName = ''
  getRoles()
}

async function removeRole({ id, roleName }: { id: number; roleName: string }) {
  try {
    await ElMessageBox.confirm(`确定删除 '${roleName}' 吗?`, '提示', { type: 'warning' })
    const result = await API.role.removeById(id)
    getRoles(roles.value.length === 1 ? page.value - 1 : page.value)
    ElMessage.success(result.message || '删除成功!')
  } catch {
    ElMessage.info('已取消删除')
  }
}

function handleSelectionChange(selection: any[]) {
  selectedRoles.value = selection
}

async function removeRoles() {
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { type: 'warning' })
    const ids = selectedRoles.value.map((role: any) => role.id)
    const result = await API.role.removeRoles(ids)
    getRoles()
    ElMessage({ type: 'success', message: '批量删除成功!' })
  } catch {
    ElMessage({ type: 'info', message: '已取消删除' })
  }
}

onMounted(getRoles)
</script>

<template>
  <div>
    <el-card class="operate-container" shadow="never">
      <div style="margin-top: 15px">
        <el-form :inline="true" size="small" label-width="140px">
          <el-form-item label="输入搜索：">
            <el-input v-model="tempSearchObj.roleName" placeholder="角色名称" style="width: 203px" />
          </el-form-item>
          <el-button type="primary" @click="search()">查询</el-button>
          <el-button @click="resetSearch()">清空</el-button>
        </el-form>
      </div>
    </el-card>
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="addRole">添加</el-button>
      <el-button size="small" @click="removeRoles()" :disabled="selectedRoles.length === 0" style="margin: 0 10px">批量删除</el-button>
    </el-card>
    <el-table border stripe v-loading="listLoading" :data="roles" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="75" />
      <el-table-column type="index" label="序号" width="100" align="center" />
      <el-table-column label="角色名称" width="500" align="center">
        <template #default="{ row }">
          <template v-if="row.edit">
            <el-input v-model="row.roleName" class="edit-input" size="small" />
            <el-button class="cancel-btn" size="small" @click="cancelEdit(row)">取消</el-button>
          </template>
          <span v-else>{{ row.roleName }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center">
        <template #default="{ row }">
          <HintButton size="small" type="info" title="分配权限" @click="router.push(`/acl/role/auth/${row.id}?roleName=${row.roleName}`)" />
          <HintButton v-if="row.edit" size="small" type="primary" title="确定" @click="updateRole(row)" />
          <HintButton v-if="!row.edit" size="small" type="primary" title="修改角色" @click="row.edit = true" />
          <HintButton size="small" type="danger" title="删除角色" @click="removeRole(row)" />
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20]" style="padding: 10px" layout="prev, pager, next, jumper, sizes, total" @current-change="getRoles" @size-change="handleSizeChange" />
  </div>
</template>

<style scoped>
.edit-input { padding-right: 100px; }
.cancel-btn { position: absolute; right: 15px; top: 10px; }
</style>
