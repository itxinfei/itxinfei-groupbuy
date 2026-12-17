<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：优惠券规则页
 */
import { ref, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '@/api/activity/couponInfo'
import activityInfoApi from '@/api/activity/activityInfo'
import categoryApi from '@/api/product/category'

defineOptions({ name: 'CouponInfoRule' })
const route = useRoute()
const router = useRouter()

const listLoading = ref(false)
const couponInfo = ref<any>({})
const saveBtnDisabled = ref(false)
const dialogSkduRangVisible = ref(false)
const keyword = ref('')
const skuInfoList = ref<any[]>([])
const dialogCateRangVisible = ref(false)
const categoryList = ref<any[]>([])
const selectCategoryList = ref<any[]>([])

function init() {
  const couponId = route.params.id as string
  fetchDataById(couponId)
  fetchRuleDataById(couponId)
  fetchCategoryList()
}

watch(() => route.path, init)

async function fetchCategoryList() {
  const response = await categoryApi.findAllList()
  selectCategoryList.value = response.data
}

async function save() {
  let rangeDesc = '可购买'
  const couponRangeList: any[] = []
  if (couponInfo.value.rangeType === 'SKU') {
    skuInfoList.value.forEach((item: any) => {
      rangeDesc += '：'
      couponRangeList.push({ rangeType: 'SKU', rangeId: item.id })
      rangeDesc += item.spuName + ','
    })
  }
  if (couponInfo.value.rangeType === 'CATEGORY') {
    rangeDesc += '分类：'
    categoryList.value.forEach((item: any) => {
      couponRangeList.push({ rangeType: 'CATEGORY', rangeId: item.id })
      rangeDesc += item.name + ','
    })
  }
  if (couponInfo.value.rangeType === 'ALL') {
    rangeDesc += '全场通用,'
  }
  if (rangeDesc.length > 3) {
    rangeDesc = rangeDesc.substring(0, rangeDesc.length - 1)
  } else {
    rangeDesc = couponInfo.value.couponName
  }
  const ruleData = {
    couponId: couponInfo.value.id,
    rangeType: couponInfo.value.rangeType,
    amount: couponInfo.value.amount,
    conditionAmount: couponInfo.value.conditionAmount,
    couponRangeList,
    rangeDesc
  }
  const response = await api.saveCouponRule(ruleData)
  ElMessage.success(response.message)
  router.push({ path: '/activity/couponInfo/list' })
}

function back() { window.history.go(-1) }

async function fetchRuleDataById(id: string) {
  const response = await api.findCouponRuleList(id)
  skuInfoList.value = response.data.skuInfoList || []
  categoryList.value = response.data.categoryList || []
}

async function fetchDataById(id: string) {
  const response = await api.getById(id)
  couponInfo.value = response.data
}

async function querySkuSearch(_queryString: string, cb: (results: any[]) => void) {
  const response = await activityInfoApi.findSkuInfoByKeyword(keyword.value)
  cb(response.data)
}

function selectSkuData(item: any) {
  skuInfoList.value.push(item)
  dialogSkduRangVisible.value = false
}

function removeSkuDataById(index: number) {
  skuInfoList.value.splice(index, 1)
}

async function selectCategory(categoryId: number | string) {
  const response = await categoryApi.getById(categoryId)
  categoryList.value.push({ id: categoryId, name: response.data.name })
  dialogCateRangVisible.value = false
}

function removeCateDataById(index: number) {
  categoryList.value.splice(index, 1)
}

onMounted(init)
</script>

<template>
  <div class="app-container">
    <h4>优惠券信息</h4>
    <table class="table table-bordered" width="100%">
      <tbody>
        <tr><th width="15%">优惠券名称</th><td width="35%"><b style="font-size: 14px">{{ couponInfo.couponName }}</b></td><th width="15%">优惠券类型</th><td width="35%">{{ couponInfo.couponTypeString }}</td></tr>
        <tr><th>发行数量</th><td>{{ couponInfo.publishCount }}</td><th>每人限领次数</th><td>{{ couponInfo.perLimit }}</td></tr>
        <tr><th>领取时间</th><td>{{ couponInfo.startTime }}至{{ couponInfo.endTime }}</td><th>过期时间</th><td>{{ couponInfo.expireTime }}</td></tr>
      </tbody>
    </table>

    <h4>添加规则</h4>
    <el-form label-width="140px" style="background: #f9f9f9; padding-top: 15px; padding-bottom: 1px">
      <el-form-item v-if="couponInfo.couponType === 'CASH'" label="现金券金额（元）" style="width: 50%"><el-input v-model="couponInfo.amount" /></el-form-item>
      <el-form-item v-if="couponInfo.couponType === 'FULL_REDUCTION'" label="满减金额（元）" style="width: 50%"><el-input v-model="couponInfo.conditionAmount" /></el-form-item>
      <el-form-item v-if="couponInfo.couponType === 'FULL_REDUCTION'" label="优惠金额（元）" style="width: 50%"><el-input v-model="couponInfo.amount" /></el-form-item>
    </el-form>

    <h4>优惠券范围选择</h4>
    <el-form label-width="0px" style="background: #f9f9f9; padding-top: 15px; padding-left: 15px; padding-bottom: 1px">
      <el-form-item>
        <el-radio-group v-model="couponInfo.rangeType">
          <el-radio value="ALL">通用</el-radio>
          <el-radio value="SKU">SKU</el-radio>
          <el-radio value="CATEGORY">分类</el-radio>
        </el-radio-group>
      </el-form-item>
    </el-form>

    <div v-if="couponInfo.rangeType === 'SKU'">
      <el-dialog title="添加范围" v-model="dialogSkduRangVisible" width="490px">
        <div style="margin-top: 20px">
          <el-form :inline="true">
            <el-form-item>
              <el-autocomplete v-model="keyword" :fetch-suggestions="querySkuSearch" :trigger-on-focus="false" class="inline-input" placeholder="请输入关键字，选择活动商品" value-key="skuName" style="width: 400px" @select="selectSkuData" />
            </el-form-item>
            <el-form-item><el-button @click="dialogSkduRangVisible = false">取消</el-button></el-form-item>
          </el-form>
        </div>
      </el-dialog>
      <h4>优惠券范围列表&nbsp;&nbsp;&nbsp;<el-button size="small" @click="dialogSkduRangVisible = true">添加优惠券范围</el-button></h4>
      <el-table v-loading="listLoading" :data="skuInfoList" border fit highlight-current-row>
        <el-table-column label="序号" width="70" align="center"><template #default="scope">{{ scope.$index + 1 }}</template></el-table-column>
        <el-table-column prop="id" label="sku ID" width="100" />
        <el-table-column prop="skuName" label="sku名称" width="120" />
        <el-table-column prop="skuCode" label="sku编号" />
        <el-table-column label="操作" width="200" align="center">
          <template #default="scope"><el-button type="danger" link size="small" @click="removeSkuDataById(scope.$index)">删除</el-button></template>
        </el-table-column>
      </el-table>
    </div>

    <div v-if="couponInfo.rangeType === 'CATEGORY'">
      <el-dialog title="添加范围" v-model="dialogCateRangVisible" width="490px">
        <div style="margin-top: 20px">
          <el-form :inline="true">
            <el-form-item>
              <el-select placeholder="请选择" style="width: 300px" @change="selectCategory">
                <el-option v-for="category in selectCategoryList" :key="category.id" :label="category.name" :value="category.id" />
              </el-select>
            </el-form-item>
            <el-form-item><el-button @click="dialogCateRangVisible = false">取消</el-button></el-form-item>
          </el-form>
        </div>
      </el-dialog>
      <h4>优惠券范围列表&nbsp;&nbsp;&nbsp;<el-button size="small" @click="dialogCateRangVisible = true">添加优惠券范围</el-button></h4>
      <el-table v-loading="listLoading" :data="categoryList" border fit highlight-current-row>
        <el-table-column label="序号" width="70" align="center"><template #default="scope">{{ scope.$index + 1 }}</template></el-table-column>
        <el-table-column prop="id" label="分类ID" width="100" />
        <el-table-column prop="name" label="名称" />
        <el-table-column label="操作" width="200" align="center">
          <template #default="scope"><el-button type="danger" link size="small" @click="removeCateDataById(scope.$index)">删除</el-button></template>
        </el-table-column>
      </el-table>
    </div>

    <div v-if="couponInfo.rangeType === 'ALL'"><span>通用</span></div>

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
