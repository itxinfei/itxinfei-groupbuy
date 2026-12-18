<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：ACL 权限管理（菜单树）列表页
 */
import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/acl/permission'
import type { FormInstance } from 'element-plus'

defineOptions({ name: 'PermissionsList' })

const sysMenuList = ref<any[]>([])
const dialogTitle = ref('')
const dialogVisible = ref(false)
const typeDisabled = ref(false)
const type0Disabled = ref(false)
const type1Disabled = ref(false)
const type2Disabled = ref(false)
const saveBtnDisabled = ref(false)
const dataFormRef = ref<FormInstance>()

const defaultForm = reactive({ id: '', parentId: '', name: '', type: 0, path: '', component: '', perms: '', icon: '', sortValue: 1, status: 1, parentName: '', to_code: '' })

async function fetchData() {
  const response = await api.getPermissionList()
  sysMenuList.value = response.data
}

async function removeDataById(id: number | string) {
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.removePermission(id)
    fetchData()
    ElMessage({ type: 'success', message: '删除成功!' })
  } catch {
    ElMessage.info('取消删除')
  }
}

function add(row?: any) {
  typeDisabled.value = false
  dialogTitle.value = row ? '添加下级节点' : '添加目录节点'
  dialogVisible.value = true
  Object.assign(defaultForm, { id: '', parentId: '', name: '', type: 0, path: '', component: '', perms: '', icon: '', sortValue: 1, status: 1, parentName: '', to_code: '' })
  if (row) {
    defaultForm.parentId = row.id
    defaultForm.parentName = row.name
    if (row.type === 0) {
      defaultForm.type = 1
      typeDisabled.value = false
      type0Disabled.value = false
      type1Disabled.value = false
      type2Disabled.value = true
    } else if (row.type === 1) {
      defaultForm.type = 2
      typeDisabled.value = true
    }
  } else {
    defaultForm.type = 0
    defaultForm.component = 'Layout'
    defaultForm.parentId = 0
    typeDisabled.value = true
  }
}

function edit(row: any) {
  dialogTitle.value = '修改节点'
  dialogVisible.value = true
  Object.assign(defaultForm, row)
  typeDisabled.value = true
}

async function saveOrUpdate() {
  if (defaultForm.type === 0 && defaultForm.parentId !== 0) {
    defaultForm.component = 'ParentView'
  }
  const valid = await dataFormRef.value?.validate().catch(() => false)
  if (valid) {
    saveBtnDisabled.value = true
    if (!defaultForm.id) {
      saveData()
    } else {
      updateData()
    }
  }
}

async function saveData() {
  const response = await api.addPermission({ ...defaultForm })
  ElMessage.success(response.message || '操作成功')
  dialogVisible.value = false
  fetchData()
}

async function updateData() {
  const response = await api.updatePermission({ ...defaultForm })
  ElMessage.success(response.message || '操作成功')
  dialogVisible.value = false
  fetchData()
}

onMounted(fetchData)
</script>

<template>
  <div class="app-container">
    <div class="tools-div">
      <el-button type="success" size="small" @click="add()">添 加</el-button>
    </div>
    <el-table :data="sysMenuList" style="width: 100%; margin-bottom: 20px; margin-top: 10px" row-key="id" border :default-expand-all="false" :tree-props="{ children: 'children' }">
      <el-table-column prop="name" label="菜单名称" width="200" />
      <el-table-column prop="code" label="权限标识" width="180" />
      <el-table-column prop="createTime" label="创建时间" width="200" />
      <el-table-column prop="updateTime" label="修改时间" width="200" />
      <el-table-column label="操作" align="center">
        <template #default="scope">
          <el-button v-if="scope.row.type !== 2" type="success" size="small" @click="add(scope.row)" title="添加下级节点">添加</el-button>
          <el-button type="primary" size="small" @click="edit(scope.row)" title="修改">修改</el-button>
          <el-button type="danger" size="small" @click="removeDataById(scope.row.id)" title="删除" :disabled="scope.row.children.length > 0">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-dialog :title="dialogTitle" v-model="dialogVisible" width="40%">
      <el-form ref="dataFormRef" :model="defaultForm" label-width="150px" size="small" style="padding-right: 40px">
        <el-form-item v-if="defaultForm.id === ''" label="上级部门"><el-input v-model="defaultForm.parentName" disabled /></el-form-item>
        <el-form-item label="菜单类型" prop="type">
          <el-radio-group v-model="defaultForm.type" :disabled="typeDisabled">
            <el-radio :value="0" :disabled="type0Disabled">目录</el-radio>
            <el-radio :value="1" :disabled="type1Disabled">菜单</el-radio>
            <el-radio :value="2" :disabled="type2Disabled">按钮</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="菜单名称" prop="name"><el-input v-model="defaultForm.name" /></el-form-item>
        <el-form-item v-if="defaultForm.type !== 0" label="组件路径"><el-input v-model="defaultForm.to_code" placeholder="请输入组件路径" /></el-form-item>
        <el-form-item v-if="defaultForm.type === 2"><el-input v-model="defaultForm.code" placeholder="请输入权限标识" maxlength="100" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false" size="small">取 消</el-button>
        <el-button type="primary" @click="saveOrUpdate()" size="small">确 定</el-button>
      </template>
    </el-dialog>
  </div>
</template>
