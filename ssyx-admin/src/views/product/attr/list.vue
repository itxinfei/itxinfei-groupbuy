<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：平台属性列表页
 */
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/product/attr'

defineOptions({ name: 'AttrList' })
const route = useRoute()
const router = useRouter()

const attrGroupId = route.params.id as string
const list = ref<any[]>([])
const listLoading = ref(true)
const multipleSelection = ref<any[]>([])

function add() { router.push({ path: '/product/attr/add', query: { attrGroupId } }) }

async function fetchData() {
  listLoading.value = true
  try {
    const response = await api.getList(attrGroupId)
    list.value = response.data
  } finally { listLoading.value = false }
}

async function removeDataById(id: number | string) {
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.removeById(id)
    fetchData()
    ElMessage({ type: 'success', message: '删除成功!' })
  } catch { ElMessage({ type: 'info', message: '已取消删除' }) }
}

function handleSelectionChange(selection: any[]) { multipleSelection.value = selection }

async function removeRows() {
  if (multipleSelection.value.length === 0) { ElMessage({ type: 'warning', message: '请选择要删除的记录!' }); return }
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    const idList = multipleSelection.value.map((item: any) => item.id)
    await api.removeRows(idList)
    fetchData()
    ElMessage({ type: 'success', message: '删除成功!' })
  } catch { ElMessage({ type: 'info', message: '已取消删除' }) }
}

function back() { router.push({ path: '/product/attrGroup/list' }) }

onMounted(fetchData)
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="add()">添加</el-button>
      <el-button size="small" @click="removeRows()" style="margin: 0 10px">批量删除</el-button>
      <el-button size="small" @click="back()">返回</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="序号" width="70" align="center">
        <template #default="scope">{{ scope.$index + 1 }}</template>
      </el-table-column>
      <el-table-column prop="name" label="属性名" />
      <el-table-column label="属性录入方式">
        <template #default="scope">{{ scope.row.inputType === 0 ? '手动录入' : '选择' }}</template>
      </el-table-column>
      <el-table-column prop="selectList" label="可选值列表" />
      <el-table-column prop="createTime" label="创建时间" />
      <el-table-column prop="updateTime" label="更新时间" />
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <router-link :to="'/product/attr/edit/' + scope.row.id">
            <el-button type="primary" link size="small">修改</el-button>
          </router-link>
          <el-button type="danger" link size="small" @click="removeDataById(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>
