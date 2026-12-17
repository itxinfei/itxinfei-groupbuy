<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：活动规则页
 */
import { ref, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '@/api/activity/activityInfo'

defineOptions({ name: 'ActivityInfoRule' })
const route = useRoute()
const router = useRouter()

const listLoading = ref(true)
const activityRule = reactive({ activityId: '', conditionAmount: '', conditionNum: '', benefitAmount: '', benefitDiscount: '', benefitLevel: '' })
const saveBtnDisabled = ref(false)
const dialogRuleVisible = ref(false)
const activityInfo = ref<any>(null)
const activityRuleList = ref<any[]>([])
const dialogRangVisible = ref(false)
const keyword = ref('')
const skuInfoList = ref<any[]>([])
const couponInfoList = ref<any[]>([])

function init() {
  const activityId = route.params.id as string
  fetchDataById(activityId)
  fetchRuleDataById(activityId)
}

watch(() => route.path, init)

function add() {
  activityRuleList.value.push({
    activityId: activityInfo.value.id,
    conditionAmount: activityRule.conditionAmount,
    conditionNum: activityRule.conditionNum,
    benefitAmount: activityRule.benefitAmount,
    benefitDiscount: activityRule.benefitDiscount
  })
  Object.assign(activityRule, { activityId: '', conditionAmount: '', conditionNum: '', benefitAmount: '', benefitDiscount: '', benefitLevel: '' })
  dialogRuleVisible.value = false
}

async function save() {
  const skuList = skuInfoList.value.map((item: any) => ({ skuId: item.id }))
  const couponIdList = couponInfoList.value.map((item: any) => item.id)
  const ruleData = {
    activityId: activityInfo.value.id,
    activityRuleList: activityRuleList.value,
    activitySkuList: skuList,
    couponIdList
  }
  const response = await api.saveActivityRule(ruleData)
  ElMessage.success(response.message)
  router.push({ path: '/activity/activityInfo/list' })
}

function removeDataById(index: number) {
  activityRuleList.value.splice(index, 1)
}

function back() { router.push({ path: '/activity/activityInfo/list' }) }

async function fetchRuleDataById(id: string) {
  const response = await api.findActivityRuleList(id)
  activityRuleList.value = response.data.activityRuleList || []
  skuInfoList.value = response.data.skuInfoList || []
  couponInfoList.value = response.data.couponInfoList || []
  listLoading.value = false
}

async function fetchDataById(id: string) {
  const response = await api.getById(id)
  activityInfo.value = response.data
}

async function querySearch(_queryString: string, cb: (results: any[]) => void) {
  const response = await api.findSkuInfoByKeyword(keyword.value)
  cb(response.data)
}

function selectData(item: any) {
  skuInfoList.value.push(item)
  dialogRangVisible.value = false
}

function removeSkuDataById(index: number) {
  skuInfoList.value.splice(index, 1)
}

onMounted(init)
</script>

<template>
  <div class="app-container">
    <h4>活动信息</h4>
    <table class="table table-striped table-bordered" width="100%">
      <tbody>
        <tr>
          <th width="15%">活动标题</th>
          <td width="35%"><b style="font-size: 14px">{{ activityInfo?.activityName }}</b></td>
          <th width="15%">活动时间</th>
          <td width="35%">{{ activityInfo?.startTime }}至{{ activityInfo?.endTime }}</td>
        </tr>
        <tr>
          <th>活动类型</th>
          <td>{{ activityInfo?.activityTypeString }}</td>
          <th>创建时间</th>
          <td>{{ activityInfo?.createTime }}</td>
        </tr>
        <tr>
          <th>活动描述</th>
          <td colspan="3">{{ activityInfo?.activityDesc }}</td>
        </tr>
      </tbody>
    </table>

    <el-dialog title="添加规则" v-model="dialogRuleVisible" width="490px">
      <el-form label-width="120px">
        <el-form-item v-if="activityInfo?.activityType === 'FULL_REDUCTION'" label="满减金额"><el-input v-model="activityRule.conditionAmount" /></el-form-item>
        <el-form-item v-if="activityInfo?.activityType === 'FULL_REDUCTION'" label="优惠金额"><el-input v-model="activityRule.benefitAmount" /></el-form-item>
        <el-form-item v-if="activityInfo?.activityType === 'FULL_DISCOUNT'" label="满减件数"><el-input v-model="activityRule.conditionNum" /></el-form-item>
        <el-form-item v-if="activityInfo?.activityType === 'FULL_DISCOUNT'" label="优惠折扣"><el-input v-model="activityRule.benefitDiscount" /></el-form-item>
        <el-form-item>
          <el-button type="primary" @click="add">添加</el-button>
          <el-button @click="dialogRuleVisible = false">取消</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <h4>
      规则列表&nbsp;&nbsp;&nbsp;
      <el-button size="small" @click="dialogRuleVisible = true">添加规则</el-button>
    </h4>
    <el-table v-loading="listLoading" :data="activityRuleList" border fit highlight-current-row>
      <el-table-column label="序号" width="70" align="center">
        <template #default="scope">{{ scope.$index + 1 }}</template>
      </el-table-column>
      <el-table-column label="活动类型">
        {{ activityInfo?.activityType === 'FULL_REDUCTION' ? '满减' : '满量打折' }}
      </el-table-column>
      <el-table-column v-if="activityInfo?.activityType === 'FULL_REDUCTION'" prop="conditionAmount" label="满减金额" />
      <el-table-column v-if="activityInfo?.activityType === 'FULL_REDUCTION'" prop="benefitAmount" label="优惠金额" />
      <el-table-column v-if="activityInfo?.activityType === 'FULL_DISCOUNT'" prop="conditionNum" label="满减量数" />
      <el-table-column v-if="activityInfo?.activityType === 'FULL_DISCOUNT'" prop="benefitDiscount" label="优惠折扣" />
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <el-button type="danger" link size="small" @click="removeDataById(scope.$index)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog title="添加活动范围" v-model="dialogRangVisible" width="490px">
      <div style="margin-top: 20px">
        <el-form :inline="true">
          <el-form-item>
            <el-autocomplete v-model="keyword" :fetch-suggestions="querySearch" :trigger-on-focus="false" class="inline-input" placeholder="请输入关键字，选择活动商品" value-key="skuName" style="width: 400px" @select="selectData" />
          </el-form-item>
          <el-form-item>
            <el-button @click="dialogRangVisible = false">取消</el-button>
          </el-form-item>
        </el-form>
      </div>
    </el-dialog>
    <h4>
      活动范围列表&nbsp;&nbsp;&nbsp;
      <el-button size="small" @click="dialogRangVisible = true">添加活动范围</el-button>
    </h4>
    <el-table v-loading="listLoading" :data="skuInfoList" border fit highlight-current-row>
      <el-table-column label="序号" width="70" align="center">
        <template #default="scope">{{ scope.$index + 1 }}</template>
      </el-table-column>
      <el-table-column prop="id" label="SKU ID" width="100" />
      <el-table-column label="图片" width="320" align="center">
        <template #default="scope"><img :src="scope.row.imgUrl" style="width: 50px" /></template>
      </el-table-column>
      <el-table-column prop="skuName" label="名称" />
      <el-table-column prop="price" label="价格" width="70" />
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <el-button type="danger" link size="small" @click="removeSkuDataById(scope.$index)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div style="margin-top: 15px">
      <el-form label-width="0px">
        <el-form-item>
          <el-button type="primary" @click="save">保存</el-button>
          <el-button @click="back">返回</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>
