<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：角色授权页（树形权限）
 */
import { ref, reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { API } from '@/api'

defineOptions({ name: 'roleAuth' })

const route = useRoute()
const router = useRouter()

const loading = ref(false)
const allPermissions = ref<any[]>([])
const defaultProps = reactive({ children: 'children', label: 'name' })
const treeRef = ref<any>()

function getCheckedIds(auths: any[], initArr: any[] = []) {
  return auths.reduce((pre: any[], item: any) => {
    if (item.select && item.level === 4) {
      pre.push(item.id)
    } else if (item.children) {
      getCheckedIds(item.children, init_arr = pre)
    }
    return pre
  }, init_arr)
}

function init() {
  const roleId = route.params.id as string
  getPermissions(roleId)
}

async function getPermissions(roleId: string) {
  const result = await API.permission.toAssign(roleId)
  allPermissions.value = result.data
  const checkedIds = getCheckedIds(allPermissions.value)
  treeRef.value?.setCheckedKeys(checkedIds)
}

async function save() {
  const ids = treeRef.value?.getCheckedKeys().join(',') || ''
  loading.value = true
  try {
    await API.permission.doAssign(route.params.id as string, ids)
    loading.value = false
    ElMessage.success('分配权限成功')
    const roleName = route.query.roleName as string
    router.replace('/acl/role/list', () => {
      if (roleName) window.location.reload()
    })
  } catch {
    loading.value = false
  }
}

onMounted(init)
</script>

<template>
  <div>
    <el-input disabled :model-value="route.query.roleName" />
    <el-tree ref="treeRef" style="margin: 20px 0" :data="allPermissions" node-key="id" show-checkbox default-expand-all :props="defaultProps" />
    <el-button :loading="loading" type="primary" @click="save">保存</el-button>
    <el-button @click="router.replace({ name: 'Role' })">取消</el-button>
  </div>
</template>
