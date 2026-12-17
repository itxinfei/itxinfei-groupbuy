<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：SKU 列表页
 */
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/product/skuInfo'
import categoryApi from '@/api/product/category'

defineOptions({ name: 'SkuInfoList' })
const router = useRouter()

const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)
const searchObj = reactive<Record<string, any>>({})
const multipleSelection = ref<any[]>([])
const categoryList = ref<any[]>([])

function changeSize(size: number) { limit.value = size; fetchData(1) }
function add() { router.push({ path: '/product/skuInfo/add' }) }

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const response = await api.getPageList(page.value, limit.value, searchObj)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

async function fetchCategoryList() {
  const response = await categoryApi.findAllList()
  categoryList.value = response.data
}

function resetSearch() { Object.keys(searchObj).forEach(k => delete searchObj[k]); fetchData() }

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

async function handlePublishStatusChange(_index: number, row: any) {
  if (row.checkStatus !== 1) {
    ElMessage({ type: 'info', message: '审核通过才可以上级或下架' })
    row.publishStatus = row.publishStatus === 1 ? 0 : 1
    return
  }
  await api.publish(row.id, row.publishStatus)
  ElMessage({ type: 'info', message: '操作成功' })
  fetchData()
}

async function handleStatusChange(_index: number, row: any) {
  await api.check(row.id, row.checkStatus)
  ElMessage({ type: 'info', message: '操作成功' })
  fetchData()
}

async function handleNewPersonChange(_index: number, row: any) {
  await api.isNewPerson(row.id, row.isNewPerson)
  ElMessage({ type: 'info', message: '操作成功' })
  fetchData()
}

onMounted(() => { fetchData(); fetchCategoryList() })
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <el-form inline>
        <el-form-item label="关键字">
          <el-input v-model="searchObj.keyword" placeholder="关键字" clearable />
        </el-form-item>
        <el-form-item label="商品分类">
          <el-select v-model="searchObj.categoryId" placeholder="请选择">
            <el-option v-for="category in categoryList" :key="category.id" :label="category.name" :value="category.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="商品类型">
          <el-select v-model="searchObj.skuType" clearable placeholder="请选择">
            <el-option value="0" label="普通商品" />
            <el-option value="1" label="秒杀商品" />
          </el-select>
        </el-form-item>
        <el-button type="primary" @click="fetchData()">查询</el-button>
        <el-button @click="resetSearch">清空</el-button>
      </el-form>
    </el-card>
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="add()">添加</el-button>
      <el-button size="small" @click="removeRows()" style="margin: 0 10px">批量删除</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" />
      <el-table-column label="SUK_ID/sku编号" width="120px">
        <template #default="scope">
          <p>ID：{{ scope.row.id }}</p>
          <p>编号：{{ scope.row.skuCode }}</p>
        </template>
      </el-table-column>
      <el-table-column prop="skuName" label="sku名称" />
      <el-table-column label="商品图片" width="140" align="center">
        <template #default="scope"><img style="height: 80px" :src="scope.row.imgUrl" /></template>
      </el-table-column>
      <el-table-column label="库存/预警库存" width="140px">
        <template #default="scope">
          <p>库存：{{ scope.row.stock }}</p>
          <p>预警库存：{{ scope.row.lowStock }}</p>
          <p>锁定库存：{{ scope.row.lockStock }}</p>
          <p>限购个数：{{ scope.row.perLimit }}</p>
        </template>
      </el-table-column>
      <el-table-column prop="price" label="价格/市场价" width="120px">
        <template #default="scope">
          <p>价格：￥{{ scope.row.price }}</p>
          <p>市场价：{{ scope.row.marketPrice }}</p>
        </template>
      </el-table-column>
      <el-table-column prop="sale" label="销量" />
      <el-table-column prop="sort" label="排序" />
      <el-table-column label="标签" width="160px">
        <template #default="scope">
          <p>上架/下架：<el-switch @change="handlePublishStatusChange(scope.$index, scope.row)" :inactive-value="0" :active-value="1" v-model="scope.row.publishStatus" /></p>
          <p>审核状态：<el-switch @change="handleStatusChange(scope.$index, scope.row)" :active-value="1" :inactive-value="0" v-model="scope.row.checkStatus" /></p>
          <p>新人专享：<el-switch @change="handleNewPersonChange(scope.$index, scope.row)" :active-value="1" :inactive-value="0" v-model="scope.row.isNewPerson" /></p>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150" align="center">
        <template #default="scope">
          <router-link :to="'/product/skuInfo/edit/' + scope.row.id">
            <el-button type="primary" link size="small">修改</el-button>
          </router-link>
          <el-button type="danger" link size="small" @click="removeDataById(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="changeSize" />
  </div>
</template>
