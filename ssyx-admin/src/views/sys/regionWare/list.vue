<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：开通区域列表页
 */
import { ref, reactive } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/sys/regionWare'
import wareApi from '@/api/sys/ware'
import regionApi from '@/api/sys/region'

defineOptions({ name: 'RegionWareList' })

const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)
const searchObj = reactive<Record<string, any>>({})
const openDialogVisible = ref(false)
const wareList = ref<any[]>([])
const keyword = ref('')
const regionWare = reactive({ regionId: '', regionName: '', wareId: '', wareName: '' })

function changeSize(size: number) { limit.value = size; fetchData(1) }

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const response = await api.getPageList(page.value, limit.value, searchObj)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

async function fetchWareList() {
  const response = await wareApi.findAllList()
  wareList.value = response.data
}

function openShow() { openDialogVisible.value = true; Object.assign(regionWare, { regionId: '', regionName: '', wareId: '', wareName: '' }); keyword.value = '' }

async function openSave() {
  const ware = wareList.value.find(item => item.id === regionWare.wareId)
  if (ware) regionWare.wareName = ware.name
  const response = await api.save({ ...regionWare })
  openDialogVisible.value = false
  if (response.code) { ElMessage({ type: 'success', message: response.message }); fetchData() }
}

async function updateStatus(id: number | string, status: number | string) {
  await api.updateStatus(id, status)
  ElMessage({ type: 'success', message: '操作成功!' })
  fetchData()
}

async function querySearch(_queryString: string, cb: (results: any[]) => void) {
  const response = await regionApi.findRegionByKeyword(keyword.value)
  cb(response.data)
}

function selectData(item: any) {
  regionWare.regionId = item.id
  regionWare.regionName = item.name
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

onMounted(() => { fetchData(); fetchWareList() })
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <el-form :inline="true">
        <el-form-item label="输入搜索："><el-input v-model="searchObj.keyword" placeholder="关键字" style="width: 203px" /></el-form-item>
        <el-button type="primary" @click="fetchData()">查询</el-button>
        <el-button @click="resetData()">清空</el-button>
      </el-form>
    </el-card>
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="openShow()">开通区域</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px">
      <el-table-column label="序号" width="70" align="center"><template #default="scope">{{ (page - 1) * limit + scope.$index + 1 }}</template></el-table-column>
      <el-table-column prop="regionName" label="区域名称" />
      <el-table-column prop="wareName" label="仓库名称" />
      <el-table-column prop="createTime" label="创建时间" />
      <el-table-column label="状态" width="120px">
        <template #default="scope"><p>{{ scope.row.status === 0 ? '未开通' : '已开通' }}</p></template>
      </el-table-column>
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <el-button type="danger" link size="small" @click="removeDataById(scope.row.id)">删除</el-button>
          <el-button v-if="scope.row.status === 0" type="primary" link size="small" @click="updateStatus(scope.row.id, 1)">开通</el-button>
          <el-button v-if="scope.row.status === 1" type="warning" link size="small" @click="updateStatus(scope.row.id, 0)">取消开通</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="changeSize" />
    <el-dialog title="开通区域" v-model="openDialogVisible" width="40%">
      <el-form label-width="150px" size="small">
        <el-form-item label="区域">
          <el-autocomplete v-model="keyword" :fetch-suggestions="querySearch" :trigger-on-focus="false" class="inline-input" placeholder="请输入区域关键字" value-key="name" style="width: 200px" @select="selectData" />
        </el-form-item>
        <el-form-item label="仓库">
          <el-select v-model="regionWare.wareId" placeholder="请选择">
            <el-option v-for="ware in wareList" :key="ware.id" :label="ware.name" :value="ware.id" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button @click="openDialogVisible = false" size="small">取 消</el-button>
          <el-button type="primary" @click="openSave()" size="small">确 定</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>
