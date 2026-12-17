<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：优惠券表单页
 */
import { ref, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '@/api/activity/couponInfo'

defineOptions({ name: 'CouponInfoForm' })
const route = useRoute()
const router = useRouter()

const couponInfo = reactive({ id: '', couponType: 'CASH', couponName: '', amount: '0', conditionAmount: '0', startTime: '', endTime: '', rangeType: 'ALL', rangeDesc: '', publishCount: '', perLimit: '1', useCount: '0', receiveCount: '', expireTime: '', publishStatus: '' })
const saveBtnDisabled = ref(false)

function init() {
  if (route.params.id) {
    fetchDataById(route.params.id as string)
  } else {
    Object.assign(couponInfo, { id: '', couponType: 'CASH', couponName: '', amount: '0', conditionAmount: '0', startTime: '', endTime: '', rangeType: 'ALL', rangeDesc: '', publishCount: '', perLimit: '1', useCount: '0', receiveCount: '', expireTime: '', publishStatus: '' })
  }
}

watch(() => route.path, init)

function saveOrUpdate() {
  saveBtnDisabled.value = true
  if (!couponInfo.id) { saveData() } else { updateData() }
}

async function saveData() {
  const response = await api.save({ ...couponInfo })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); router.push({ path: '/activity/couponInfo/list' }) }
}
async function updateData() {
  const response = await api.updateById({ ...couponInfo })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); router.push({ path: '/activity/couponInfo/list' }) }
}
function back() { router.push({ path: '/activity/couponInfo/list' }) }
async function fetchDataById(id: string) { const response = await api.getById(id); Object.assign(couponInfo, response.data) }

onMounted(init)
</script>

<template>
  <div class="app-container">
    <el-form label-width="120px">
      <el-form-item label="优惠券名称"><el-input v-model="couponInfo.couponName" /></el-form-item>
      <el-form-item label="优惠券类型">
        <el-radio-group v-model="couponInfo.couponType">
          <el-radio value="CASH">现金券</el-radio>
          <el-radio value="FULL_REDUCTION">满减券</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="发行数量"><el-input v-model="couponInfo.publishCount" /></el-form-item>
      <el-form-item label="领取时间">
        <el-date-picker v-model="couponInfo.startTime" type="date" placeholder="选择开始日期" value-format="YYYY-MM-DD" />
        至
        <el-date-picker v-model="couponInfo.endTime" type="date" placeholder="选择结束日期" value-format="YYYY-MM-DD" />
      </el-form-item>
      <el-form-item label="过期时间">
        <el-date-picker v-model="couponInfo.expireTime" type="datetime" placeholder="选择过期时间" value-format="YYYY-MM-DD HH:mm:ss" />
      </el-form-item>
      <el-form-item>
        <el-button :disabled="saveBtnDisabled" type="primary" @click="saveOrUpdate">保存</el-button>
        <el-button @click="back">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
