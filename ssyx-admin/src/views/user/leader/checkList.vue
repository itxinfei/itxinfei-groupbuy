<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：团长待审核列表页
 */
import { ref, reactive, watch } from 'vue'
import { ElMessage } from 'element-plus'
import api from '@/api/user/leader'
import regionApi from '@/api/sys/region'

defineOptions({ name: 'LeaderCheck' })

const BASE_API = import.meta.env.VITE_APP_BASE_API || ''
const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)
const searchObj = reactive<Record<string, any>>({})
const provinceList = ref<any[]>([])
const cityList = ref<any[]>([])
const districtList = ref<any[]>([])
const dialogVisible = ref(false)
const saveBtnDisabled = ref(false)
const leader = reactive({ id: '', userId: '1', regionId: '', name: '', phone: '', idNo: '', idNoUrl1: '', idNoUrl2: '', takeName: '', takeType: '1', province: '', city: '', district: '', detailAddress: '', longitude: '', latitude: '', haveStore: '1', storePath: '', workTime: '', workStatus: '1', checkStatus: '0' })

function changeSize(size: number) { limit.value = size; fetchData(1) }

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const response = await api.getPageCheckList(page.value, limit.value)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

async function check(id: number | string, status: number | string) {
  await api.check(id, status)
  ElMessage({ type: 'success', message: '操作成功!' })
  fetchData()
}

function resetData() { Object.keys(searchObj).forEach(k => delete searchObj[k]); fetchData() }

function add() { dialogVisible.value = true; Object.assign(leader, { id: '', userId: '1', name: '', phone: '', idNo: '', idNoUrl1: '', idNoUrl2: '', takeName: '', province: '', city: '', district: '', detailAddress: '', longitude: '', latitude: '', haveStore: '1', storePath: '', workTime: '', workStatus: '1', checkStatus: '0' }) }

async function edit(id: number | string) {
  dialogVisible.value = true
  const response = await api.getById(id)
  Object.assign(leader, response.data)
}

function saveOrUpdate() {
  saveBtnDisabled.value = true
  if (!leader.id) { saveData() } else { updateData() }
}

async function saveData() {
  const response = await api.save({ ...leader })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); dialogVisible.value = false; fetchData(page.value) }
}
async function updateData() {
  const response = await api.updateById({ ...leader })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); dialogVisible.value = false; fetchData(page.value) }
}

async function initProvince() {
  const response = await regionApi.findByParentId('86')
  provinceList.value = response.data
}
async function provinceChanged(id: number | string) {
  const response = await regionApi.findByParentId(id)
  cityList.value = response.data
}
async function cityChanged(id: number | string) {
  const response = await regionApi.findByParentId(id)
  districtList.value = response.data
}

function handleSuccess(response: any) {
  leader.storePath = response.data
}

function beforeUpload(file: File) {
  const isJPG = file.type === 'image/jpeg'
  const isLt2M = file.size / 1024 / 1024 < 2
  if (!isJPG) ElMessage.error('上传封面图片只能是 JPG 格式!')
  if (!isLt2M) ElMessage.error('上传封面图片大小不能超过 2MB!')
  return isJPG && isLt2M
}

onMounted(() => { fetchData(); initProvince() })
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <el-form :inline="true">
        <el-form-item label="输入搜索："><el-input v-model="searchObj.keyword" placeholder="关键字" style="width: 203px" /></el-form-item>
        <el-button type="primary" @click="fetchData()">查询</el-button>
        <el-button @click="resetData()">清空</el-button>
        <el-button size="small" @click="add">添 加</el-button>
      </el-form>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px">
      <el-table-column label="序号" width="70" align="center"><template #default="scope">{{ (page - 1) * limit + scope.$index + 1 }}</template></el-table-column>
      <el-table-column prop="name" label="姓名" width="100px" />
      <el-table-column prop="phone" label="手机号码" width="100px" />
      <el-table-column prop="takeName" label="提货点名称" />
      <el-table-column prop="param.provinceName" label="省" width="70px" />
      <el-table-column prop="param.cityName" label="城市" width="70px" />
      <el-table-column prop="param.districtName" label="区/县" width="70px" />
      <el-table-column prop="createTime" label="申请时间" width="155px" />
      <el-table-column label="操作" width="150" align="center">
        <template #default="scope">
          <el-button type="primary" link size="small" @click="check(scope.row.id, 1)">审核通过</el-button>
          <el-button type="danger" link size="small" @click="check(scope.row.id, 0)">审核不通过</el-button>
          <el-button type="primary" link size="small" @click="edit(scope.row.id)">修改</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="changeSize" />

    <el-dialog title="添加/修改" v-model="dialogVisible" width="60%">
      <el-form label-width="150px" size="small" style="padding-right: 40px">
        <el-form-item label="团长名称"><el-input v-model="leader.name" /></el-form-item>
        <el-form-item label="手机号码"><el-input v-model="leader.phone" /></el-form-item>
        <el-form-item label="身份证"><el-input v-model="leader.idNo" /></el-form-item>
        <el-form-item label="提货点名称"><el-input v-model="leader.takeName" /></el-form-item>
        <el-form-item label="选择地址">
          <el-select v-model="leader.province" placeholder="请选择省" @change="provinceChanged">
            <el-option v-for="item in provinceList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
          <el-select v-model="leader.city" placeholder="请选择市" @change="cityChanged" style="margin-left: 10px">
            <el-option v-for="item in cityList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
          <el-select v-model="leader.district" placeholder="请选择区" style="margin-left: 10px">
            <el-option v-for="item in districtList" :key="item.id" :label="item.name" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="详细地址"><el-input v-model="leader.detailAddress" /></el-form-item>
        <el-form-item label="经度"><el-input v-model="leader.longitude" /></el-form-item>
        <el-form-item label="纬度"><el-input v-model="leader.latitude" /></el-form-item>
        <el-form-item label="门店照片">
          <el-upload :show-file-list="false" :on-success="handleSuccess" :before-upload="beforeUpload" :action="BASE_API + '/admin/sys/file/fileUpload'" class="avatar-uploader">
            <img :src="leader.storePath" width="150px" />
          </el-upload>
        </el-form-item>
        <el-form-item label="营业时间"><el-input v-model="leader.workTime" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false" size="small">取 消</el-button>
        <el-button type="primary" @click="saveOrUpdate()" size="small">确 定</el-button>
      </template>
    </el-dialog>
  </div>
</template>
