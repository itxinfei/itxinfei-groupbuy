<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：订单列表页
 */
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import api from '@/api/order/orderInfo'
import wareApi from '@/api/sys/ware'

defineOptions({ name: 'OrderInfoList' })

const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)
const searchObj = reactive<Record<string, any>>({})
const wareList = ref<any[]>([])

function changeSize(size: number) { limit.value = size; fetchData(1) }

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    if (searchObj.times && (searchObj.times as any[]).length === 2) {
      searchObj.createTimeBegin = (searchObj.times as any[])[0]
      searchObj.createTimeEnd = (searchObj.times as any[])[1]
      delete searchObj.times
    }
    const response = await api.getPageList(page.value, limit.value, searchObj)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

async function fetchWareList() {
  const response = await wareApi.findAllList()
  wareList.value = response.data
}

function resetSearch() { Object.keys(searchObj).forEach(k => delete searchObj[k]); fetchData() }

onMounted(() => { fetchData(); fetchWareList() })
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <el-form inline>
        <el-form-item label="订单号">
          <el-input v-model="searchObj.outTradeNo" placeholder="订单号" clearable />
        </el-form-item>
        <el-form-item label="订单状态">
          <el-select v-model="searchObj.orderStatus" clearable placeholder="订单状态">
            <el-option value="UNPAID" label="未支付" />
            <el-option value="WAITING_DELEVER" label="已支付，待发货" />
            <el-option value="DELEVERED" label="已发货" />
            <el-option value="WAITING_SIGN" label="待签收" />
            <el-option value="FINISHED" label="已完结" />
            <el-option value="CANCEL" label="已取消" />
          </el-select>
        </el-form-item>
        <el-form-item label="下单时间">
          <el-date-picker v-model="searchObj.times" type="datetimerange" range-separator="至" start-placeholder="开始时间" end-placeholder="结束时间" value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
        <el-form-item label="仓库">
          <el-select v-model="searchObj.wareId" placeholder="请选择" @change="fetchData">
            <el-option v-for="ware in wareList" :key="ware.id" :label="ware.name" :value="ware.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="收货人">
          <el-input v-model="searchObj.receiver" placeholder="收货人姓名/手机" clearable />
        </el-form-item>
        <el-button type="primary" @click="fetchData()">查询</el-button>
        <el-button @click="resetSearch">清空</el-button>
      </el-form>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px">
      <el-table-column label="序号" width="55" align="center"><template #default="scope">{{ (page - 1) * limit + scope.$index + 1 }}</template></el-table-column>
      <el-table-column prop="orderNo" label="订单号" width="130" />
      <el-table-column label="订单金额" width="140px">
        <template #default="scope">
          <p>总额：￥{{ scope.row.totalAmount }}</p>
          <p>促销：{{ scope.row.activityAmount }}</p>
          <p>优惠券：￥{{ scope.row.couponAmount }}</p>
        </template>
      </el-table-column>
      <el-table-column label="收货人" width="160px">
        <template #default="scope">
          <p>姓名：{{ scope.row.receiverName }}</p>
          <p>电话：{{ scope.row.receiverPhone }}</p>
        </template>
      </el-table-column>
      <el-table-column label="团长信息">
        <template #default="scope">
          <p>姓名：{{ scope.row.leaderName }}</p>
          <p>提货点：{{ scope.row.takeName }}</p>
        </template>
      </el-table-column>
      <el-table-column label="操作时间" width="200px">
        <template #default="scope">
          <p>创建：{{ scope.row.createTime }}</p>
          <p>支付：{{ scope.row.paymentTime }}</p>
        </template>
      </el-table-column>
      <el-table-column prop="param.orderStatusName" label="订单状态" width="100" />
      <el-table-column label="操作" width="130" align="center">
        <template #default="scope">
          <router-link :to="'/order/orderInfo/show/' + scope.row.id">
            <el-button type="primary" size="small">查看</el-button>
          </router-link>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="changeSize" />
  </div>
</template>
