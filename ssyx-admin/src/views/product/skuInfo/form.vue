<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：SKU 表单页（含图片上传、属性回显）
 */
import { ref, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '@/api/product/skuInfo'
import categoryApi from '@/api/product/category'
import attrGroupApi from '@/api/product/attrGroup'
import attrApi from '@/api/product/attr'

defineOptions({ name: 'SkuInfoForm' })
const route = useRoute()
const router = useRouter()

const BASE_API = import.meta.env.VITE_APP_BASE_API || ''
const skuInfo = reactive({
  id: '', categoryId: '', attrGroupId: '', skuType: 0, skuName: '', perLimit: 1, isNewPerson: 0, sort: '', imgUrl: '',
  skuCode: '', price: '', marketPrice: '', stock: '', lowStock: '', skuAttrValueList: [] as any[], skuPosterList: [] as any[], skuImagesList: [] as any[]
})
const saveBtnDisabled = ref(false)
const categoryList = ref<any[]>([])
const attrGroupList = ref<any[]>([])
const attrList = ref<any[]>([])
const fileList = ref<any[]>([])
const filePosterList = ref<any[]>([])
const dialogImageUrl = ref('')
const dialogImageVisible = ref(false)

function init() {
  if (route.params.id) {
    fetchDataById(route.params.id as string)
  } else {
    Object.assign(skuInfo, { id: '', categoryId: '', attrGroupId: '', skuType: 0, skuName: '', perLimit: 1, isNewPerson: 0, sort: '', imgUrl: '', skuCode: '', price: '', marketPrice: '', stock: '', lowStock: '', skuAttrValueList: [], skuPosterList: [], skuImagesList: [] })
  }
  fetchCategoryList()
  fetchAttrGroupList()
}

watch(() => route.path, init)

async function fetchCategoryList() {
  const response = await categoryApi.findAllList()
  categoryList.value = response.data
}
async function fetchAttrGroupList() {
  const response = await attrGroupApi.findAllList()
  attrGroupList.value = response.data
}
async function fetchAttrList(attrGroupId: number | string) {
  const response = await attrApi.getList(attrGroupId)
  attrList.value = response.data
  if (skuInfo.skuAttrValueList.length > 0) {
    attrList.value.forEach((attrItem: any) => {
      skuInfo.skuAttrValueList.forEach((valueItem: any) => {
        if (attrItem.id === valueItem.attrId) attrItem.value = valueItem.attrValue
      })
    })
  }
}

function getParamSelectList(selectList: string) {
  return selectList ? selectList.split(',') : []
}

function selectAttrChange(attrGroupId: number | string) {
  fetchAttrList(attrGroupId)
}

function saveOrUpdate() {
  if (!skuInfo.id) { saveData() } else { updateData() }
}

async function saveData() {
  const attrListArray: any[] = []
  attrList.value.forEach((item: any) => {
    attrListArray.push({ attrId: item.id, attrName: item.name, attrValue: item.value })
  })
  skuInfo.skuAttrValueList = attrListArray
  if (skuInfo.skuImagesList.length > 0) {
    skuInfo.imgUrl = skuInfo.skuImagesList[0].imgUrl
  }
  const response = await api.save({ ...skuInfo })
  if (response.code) {
    ElMessage({ type: 'success', message: response.message })
    router.push({ path: '/product/skuInfo/list' })
    saveBtnDisabled.value = false
  }
}

async function updateData() {
  const attrListArray: any[] = []
  attrList.value.forEach((item: any) => {
    attrListArray.push({ attrId: item.id, attrName: item.name, attrValue: item.value })
  })
  skuInfo.skuAttrValueList = attrListArray
  if (skuInfo.skuImagesList.length > 0) {
    skuInfo.imgUrl = skuInfo.skuImagesList[0].imgUrl
  }
  const response = await api.updateById({ ...skuInfo })
  if (response.code) {
    ElMessage({ type: 'success', message: response.message })
    router.push({ path: '/product/skuInfo/list' })
  }
}

function back() { router.push({ path: '/product/skuInfo/list' }) }

async function fetchDataById(id: string) {
  const response = await api.getById(id)
  Object.assign(skuInfo, response.data)
  fetchAttrList(skuInfo.attrGroupId)
  skuInfo.skuImagesList.forEach((item: any) => { fileList.value.push({ url: item.imgUrl }) })
  skuInfo.skuPosterList.forEach((item: any) => { filePosterList.value.push({ url: item.imgUrl }) })
}

function beforeUpload(file: File) {
  const isJPG = file.type === 'image/jpeg'
  const isPNG = file.type === 'image/png'
  const isGIF = file.type === 'image/gif'
  const isLt2M = file.size / 1024 / 1024 < 2
  if (!isJPG && !isPNG && !isGIF) { ElMessage.error('上传头像图片只能是 JPG、PNG 或 GIF 格式!'); return false }
  if (!isLt2M) { ElMessage.error('上传头像图片大小不能超过 2MB!'); return false }
  return true
}

function onUploadSuccess(_res: any, file: any) {
  skuInfo.skuImagesList.push({ imgName: file.name, imgUrl: file.response?.data || '' })
}

function onUploadPreview(file: any) {
  dialogImageUrl.value = file.url
  dialogImageVisible.value = true
}

function onUploadRemove(_file: any, _fileList: any[]) {
  const list = skuInfo.skuImagesList.filter(item => item.imgUrl !== _file.url)
  skuInfo.skuImagesList = list
}

function onUploadPosterSuccess(_res: any, file: any) {
  skuInfo.skuPosterList.push({ imgName: file.name, imgUrl: file.response?.data || '' })
}

function onUploadPosterRemove(_file: any, _fileList: any[]) {
  const list = skuInfo.skuPosterList.filter(item => item.imgUrl !== _file.url)
  skuInfo.skuPosterList = list
}

onMounted(init)
</script>

<template>
  <div class="app-container">
    <el-form label-width="120px" size="small">
      <div class="section-title"><h3>基本信息</h3></div>
      <el-form-item label="sku名称"><el-input v-model="skuInfo.skuName" /></el-form-item>
      <el-form-item label="商品分类">
        <el-select v-model="skuInfo.categoryId" placeholder="请选择">
          <el-option v-for="category in categoryList" :key="category.id" :label="category.name" :value="category.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="SKU编号"><el-input v-model="skuInfo.skuCode" /></el-form-item>
      <el-form-item label="商品售价"><el-input v-model="skuInfo.price" /></el-form-item>
      <el-form-item label="市场价"><el-input v-model="skuInfo.marketPrice" /></el-form-item>
      <el-form-item label="是否新人专享">
        <el-radio-group v-model="skuInfo.isNewPerson">
          <el-radio :value="0">否</el-radio>
          <el-radio :value="1">是</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="排序"><el-input v-model="skuInfo.sort" /></el-form-item>

      <div class="section-title"><h3>平台属性</h3></div>
      <el-form-item label="属性分组">
        <el-select v-model="skuInfo.attrGroupId" placeholder="请选择" @change="selectAttrChange">
          <el-option v-for="attrGroup in attrGroupList" :key="attrGroup.id" :label="attrGroup.name" :value="attrGroup.id" />
        </el-select>
      </el-form-item>
      <el-form-item label="平台属性">
        <el-card shadow="never" class="cardBg">
          <div v-for="(item, index) in attrList" :key="item.id" :class="{ littleMarginTop: index !== 0 }">
            <div class="paramInputLabel">{{ item.name }}:</div>
            <el-select v-if="item.inputType === 1" v-model="item.value" style="width: 300px">
              <el-option v-for="opt in getParamSelectList(item.selectList)" :key="opt" :label="opt" :value="opt" />
            </el-select>
            <el-input v-else v-model="item.value" style="width: 300px" />
          </div>
        </el-card>
      </el-form-item>

      <div class="section-title"><h3>商品图片</h3></div>
      <el-form-item label="图片上传">
        <el-upload :on-success="onUploadSuccess" :before-upload="beforeUpload" :on-preview="onUploadPreview" :on-remove="onUploadRemove" :multiple="true" :action="BASE_API + '/admin/product/fileUpload'" class="upload-demo" list-type="picture-card" :file-list="fileList">
          <el-icon><Plus /></el-icon>
          <template #tip><div class="el-upload__tip">只能上传jpg/png/gif文件，且不超过2MB</div></template>
        </el-upload>
      </el-form-item>

      <div class="section-title"><h3>商品库存</h3></div>
      <el-form-item label="商品库存"><el-input v-model="skuInfo.stock" /></el-form-item>
      <el-form-item label="商品预警库存"><el-input v-model="skuInfo.lowStock" /></el-form-item>
      <el-form-item label="限购个数"><el-input v-model="skuInfo.perLimit" /></el-form-item>

      <div class="section-title"><h3>商品海报</h3></div>
      <el-form-item label="上传海报">
        <el-upload :on-success="onUploadPosterSuccess" :before-upload="beforeUpload" :on-preview="onUploadPreview" :on-remove="onUploadPosterRemove" :multiple="true" :action="BASE_API + '/admin/product/fileUpload'" class="upload-demo" list-type="picture-card" :file-list="filePosterList">
          <el-icon><Plus /></el-icon>
          <template #tip><div class="el-upload__tip">只能上传jpg/png/gif文件，且不超过2MB</div></template>
        </el-upload>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="saveOrUpdate">保存</el-button>
        <el-button @click="back">返回</el-button>
      </el-form-item>
    </el-form>
    <el-dialog v-model="dialogImageVisible">
      <img :src="dialogImageUrl" width="100%" alt="" />
    </el-dialog>
  </div>
</template>

<style scoped>
.section-title { background-color: #E0E0E0; width: 100%; padding: 0 10px; margin: 10px 0; }
.littleMarginTop { margin-top: 10px; }
.paramInput { width: 250px; }
.paramInputLabel { display: inline-block; width: 100px; text-align: right; padding-right: 10px; }
.cardBg { background: #F8F9FC; }
</style>
