<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：秒杀 SKU 列表页
 */
import { ref, reactive } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/activity/seckillSku'
import skuApi from '@/api/product/skuInfo'

defineOptions({ name: 'SeckillSkuList' })
const route = useRoute()
const router = useRouter()

const seckillId = route.query.seckillId as string
const seckillTimeId = route.query.seckillTimeId as string
const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)
const searchObj = reactive<Record<string, any>>({})
const selectDialogVisible = ref(false)
const dialogData = reactive({ list: [] as any[], total: 0, page: 1, limit: 5, multipleSelection: [] as any[] })
const editDialogVisible = ref(false)
const seckillSku = reactive({ id: '', seckillId: '', seckillTimeId: '', skuId: '', seckillPrice: '', seckillStock: '', seckillLimit: '', seckillSort: '', skuName: '', imgUrl: '', skuInfo: { skuName: '', skuCode: '', price: '', stock: '' } })

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    searchObj.seckillId = seckillId
    searchObj.seckillTimeId = seckillTimeId
    const response = await api.getPageList(page.value, limit.value, searchObj)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

function addSku() { selectDialogVisible.value = true; getDialogList() }

async function getDialogList() {
  const response = await skuApi.getPageList(dialogData.page, dialogData.limit, [])
  dialogData.list = response.data.records
  dialogData.total = response.data.total
}

function handleDialogSizeChange(val: number) { dialogData.limit = val; getDialogList() }
function handleDialogCurrentChange(val: number) { dialogData.page = val; getDialogList() }
function handleDialogSelectionChange(val: any[]) { dialogData.multipleSelection = val }

async function handleSelectDialogConfirm() {
  if (dialogData.multipleSelection.length < 1) {
    ElMessage({ message: '请选择一条记录', type: 'warning', duration: 1000 })
    return
  }
  const selectSkuInfos = dialogData.multipleSelection.map((item: any) => ({ skuId: item.id, seckillId: seckillId, seckillTimeId: seckillTimeId, skuName: item.skuName, imgUrl: item.imgUrl }))
  try {
    await ElMessageBox.confirm('使用要进行添加操作?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    const response = await api.save(selectSkuInfos)
    if (response.code) {
      ElMessage({ type: 'success', message: response.message })
      selectDialogVisible.value = false
      fetchData(1)
    }
  } catch { /* cancel */ }
}

function handleUpdate(row: any) { editDialogVisible.value = true; Object.assign(seckillSku, row) }

async function updateData() {
  const response = await api.updateById({ ...seckillSku })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); editDialogVisible.value = false; fetchData(1) }
}

async function removeDataById(id: number | string) {
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.removeById(id)
    fetchData(page.value)
    ElMessage({ type: 'success', message: '删除成功!' })
  } catch { ElMessage({ type: 'info', message: '已取消删除' }) }
}

onMounted(() => fetchData())
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never" style="margin-top: 0">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="addSku()" :disabled="false">添加</el-button>
      <el-button size="small" @click="router.back()" style="margin: 0 10px">返回</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px">
      <el-table-column label="序号" width="70" align="center"><template #default="scope">{{ (page - 1) * limit + scope.$index + 1 }}</template></el-table-column>
      <el-table-column prop="skuInfo.skuName" label="商品名称" />
      <el-table-column prop="skuInfo.skuCode" label="商品编号" />
      <el-table-column prop="skuInfo.price" label="商品价格" />
      <el-table-column prop="skuInfo.stock" label="剩余数量" />
      <el-table-column prop="seckillPrice" label="秒杀价格" />
      <el-table-column prop="seckillStock" label="秒杀数量" />
      <el-table-column prop="seckillLimit" label="每人限购数量" />
      <el-table-column prop="seckillSort" label="排序" />
      <el-table-column prop="createTime" label="创建时间" />
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <el-button type="primary" link @click="handleUpdate(scope.row)">修改</el-button>
          <el-button type="danger" link @click="removeDataById(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="(s: number) => { limit = s; fetchData(1) }" />

    <el-dialog title="添加商品" v-model="selectDialogVisible" width="40%">
      <el-table :data="dialogData.list" @selection-change="handleDialogSelectionChange" border>
        <el-table-column type="selection" width="60" align="center" />
        <el-table-column label="商品名称" align="center"><template #default="scope">{{ scope.row.skuName }}</template></el-table-column>
        <el-table-column label="货号" width="160" align="center"><template #default="scope">{{ scope.row.skuCode }}</template></el-table-column>
        <el-table-column label="价格" width="120" align="center"><template #default="scope">￥{{ scope.row.price }}</template></el-table-column>
      </el-table>
      <div style="margin-top: 10px">
        <el-pagination background @size-change="handleDialogSizeChange" @current-change="handleDialogCurrentChange" layout="prev, pager, next" :current-page="dialogData.page" :page-size="dialogData.limit" :page-sizes="[5, 10, 15]" :total="dialogData.total" />
      </div>
      <template #footer>
        <el-button size="small" @click="selectDialogVisible = false">取 消</el-button>
        <el-button size="small" type="primary" @click="handleSelectDialogConfirm()">确 定</el-button>
      </template>
    </el-dialog>

    <el-dialog title="编辑秒杀商品信息" v-model="editDialogVisible" width="40%">
      <el-form label-width="150px" size="small">
        <el-form-item label="商品名称："><span>{{ seckillSku.skuInfo.skuName }}</span></el-form-item>
        <el-form-item label="sku编号："><span>{{ seckillSku.skuInfo.skuCode }}</span></el-form-item>
        <el-form-item label="sku价格："><span>￥{{ seckillSku.skuInfo.price }}</span></el-form-item>
        <el-form-item label="秒杀价格："><el-input v-model="seckillSku.seckillPrice" /></el-form-item>
        <el-form-item label="剩余数量："><span>{{ seckillSku.skuInfo.stock }}</span></el-form-item>
        <el-form-item label="秒杀数量："><el-input v-model="seckillSku.seckillStock" /></el-form-item>
        <el-form-item label="限购数量："><el-input v-model="seckillSku.seckillLimit" /></el-form-item>
        <el-form-item label="排序："><el-input v-model="seckillSku.seckillSort" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editDialogVisible = false" size="small">取 消</el-button>
        <el-button type="primary" @click="updateData()" size="small">确 定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.operate-container { margin-top: 0; }
</style>
