<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：平台属性分组列表页
 */
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/product/attrGroup'

defineOptions({ name: 'AttrGroupList' })
const router = useRouter()

const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)
const searchObj = reactive<Record<string, any>>({})
const multipleSelection = ref<any[]>([])

function changeSize(size: number) { limit.value = size; fetchData(1) }
function add() { router.push({ path: '/product/attrGroup/add' }) }

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const response = await api.getPageList(page.value, limit.value, searchObj)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

function resetData() { Object.keys(searchObj).forEach(k => delete searchObj[k]); fetchData() }

async function removeDataById(id: number | string) {
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.removeById(id)
    fetchData(page.value)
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
    fetchData(page.value)
    ElMessage({ type: 'success', message: '删除成功!' })
  } catch { ElMessage({ type: 'info', message: '已取消删除' }) }
}

onMounted(() => fetchData())
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <el-form :inline="true">
        <el-form-item label="输入搜索："><el-input v-model="searchObj.name" placeholder="关键字" style="width: 203px" /></el-form-item>
        <el-button type="primary" @click="fetchData()">查询</el-button>
        <el-button @click="resetData()">清空</el-button>
      </el-form>
    </el-card>
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="add()">添加</el-button>
      <el-button size="small" @click="removeRows()" style="margin: 0 10px">批量删除</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="序号" width="70" align="center">
        <template #default="scope">{{ (page - 1) * limit + scope.$index + 1 }}</template>
      </el-table-column>
      <el-table-column prop="name" label="组名" />
      <el-table-column prop="sort" label="排序" />
      <el-table-column prop="remark" label="备注" />
      <el-table-column prop="createTime" label="创建时间" />
      <el-table-column prop="updateTime" label="更新时间" />
      <el-table-column label="设置" width="200" align="center">
        <template #default="scope">
          <router-link :to="'/product/attr/list/' + scope.row.id">
            <el-button size="small">平台属性列表</el-button>
          </router-link>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <router-link :to="'/product/attrGroup/edit/' + scope.row.id">
            <el-button type="primary" link size="small">修改</el-button>
          </router-link>
          <el-button type="danger" link size="small" @click="removeDataById(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="changeSize" />
  </div>
</template>
