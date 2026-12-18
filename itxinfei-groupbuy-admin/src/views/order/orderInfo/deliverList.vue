<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：发货列表页
 */
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import api from '@/api/order/orderInfo'
import driverApi from '@/api/user/driver'
import wareApi from '@/api/sys/ware'

defineOptions({ name: 'DetailList' })

const list = ref<any[]>([])
const listLoading = ref(false)
const searchObj = reactive<Record<string, any>>({})
const wareList = ref<any[]>([])
const receiveDialogVisible = ref(false)
const receiveList = ref<any[]>([])
const sendDialogVisible = ref(false)
const leaderId = ref<number | string | null>(null)
const driverList = ref<any[]>([])
const driver = ref<any>(null)

async function fetchData() {
  listLoading.value = true
  try {
    const response = await api.findReceiveList(searchObj.wareId, searchObj.date)
    list.value = response.data
  } finally { listLoading.value = false }
}

async function fetchWareList() {
  const response = await wareApi.findAllList()
  wareList.value = response.data
}

async function fetchReceiveList(leaderid: number | string) {
  receiveDialogVisible.value = true
  const response = await api.findLeaderReceiveList(leaderid, searchObj.date)
  receiveList.value = response.data
}

async function send(leaderIdVal: number | string) {
  sendDialogVisible.value = true
  leaderId.value = leaderIdVal
  const response = await driverApi.findDriver(searchObj.wareId)
  driverList.value = response.data
}

async function sendSave() {
  const orderDeliverVo = {
    deliverDate: searchObj.date,
    leaderId: leaderId.value,
    driverId: driver.value.id,
    driverName: driver.value.name,
    driverPhone: driver.value.phone
  }
  await api.deliver(orderDeliverVo)
  ElMessage({ type: 'success', message: '发货成功!' })
  fetchData()
}

function resetSearch() { Object.keys(searchObj).forEach(k => delete searchObj[k]); fetchData() }

onMounted(() => fetchWareList())
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <el-form inline>
        <el-form-item label="下单时间">
          <el-date-picker v-model="searchObj.date" type="date" placeholder="选择开始日期" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="仓库">
          <el-select v-model="searchObj.wareId" placeholder="请选择" @change="fetchData">
            <el-option v-for="ware in wareList" :key="ware.id" :label="ware.name" :value="ware.id" />
          </el-select>
        </el-form-item>
        <el-button type="primary" @click="fetchData()">查询</el-button>
        <el-button @click="resetSearch">清空</el-button>
      </el-form>
    </el-card>
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" style="margin: 0 10px">打印</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" border fit highlight-current-row>
      <el-table-column type="index" label="序号" width="50" align="center" />
      <el-table-column prop="leaderName" label="团长" width="90" />
      <el-table-column prop="leaderPhone" label="团长电话" width="100" />
      <el-table-column prop="takeName" label="提货点" width="130" />
      <el-table-column prop="skuNum" label="商品数量" width="80" />
      <el-table-column prop="driverName" label="司机" width="90" />
      <el-table-column prop="driverPhone" label="司机电话" width="100" />
      <el-table-column prop="deliverDate" label="配送日期" width="100" />
      <el-table-column prop="createTime" label="配送时间" />
      <el-table-column label="状态" width="100">
        <template #default="scope">{{ scope.row.deliverStatus === 0 ? '未发货' : scope.row.deliverStatus === 1 ? '已发货' : '已收货' }}</template>
      </el-table-column>
      <el-table-column label="操作" width="140" align="center">
        <template #default="scope">
          <el-button type="primary" link size="small" @click="fetchReceiveList(scope.row.leaderId)">发货明细</el-button>
          <el-button v-if="scope.row.deliverStatus === 0" type="primary" link size="small" @click="send(scope.row.leaderId)">发货</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog title="发货清单" v-model="receiveDialogVisible" width="40%">
      <el-table :data="receiveList" border fit highlight-current-row>
        <el-table-column type="index" label="序号" width="50" align="center" />
        <el-table-column prop="skuName" label="商品" />
        <el-table-column prop="skuNum" label="商品数量" width="130" />
      </el-table>
      <template #footer>
        <el-button @click="receiveDialogVisible = false" size="small">取 消</el-button>
      </template>
    </el-dialog>

    <el-dialog title="发货" v-model="sendDialogVisible" width="40%">
      <el-form label-width="150px" size="small">
        <el-form-item label="司机：">
          <el-select v-model="driver" placeholder="请选择">
            <el-option v-for="d in driverList" :key="d.id" :label="d.name" :value="d" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button @click="sendDialogVisible = false" size="small">取 消</el-button>
          <el-button type="primary" @click="sendSave()" size="small">确 定</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>
