<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：商品分类表单页
 */
import { ref, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '@/api/product/category'
import type { FormInstance } from 'element-plus'

defineOptions({ name: 'CategoryForm' })
const route = useRoute()
const router = useRouter()

const category = reactive({ id: '', name: '', status: '', sort: '' })
const saveBtnDisabled = ref(false)
const categoryFormRef = ref<FormInstance>()

const isNum = (_r: any, v: string, cb: any) => {
  /^[0-9]*$/.test(v) ? cb() : cb(new Error('只能为数字'))
}

const validateRules = {
  name: [{ required: true, trigger: 'blur', message: '必须输入' }],
  sort: [{ required: true, trigger: 'blur', message: '必须输入' }, { validator: isNum, trigger: 'blur' }]
}

function init() {
  if (route.params.id) {
    fetchDataById(route.params.id as string)
  } else {
    Object.assign(category, { id: '', name: '', status: '', sort: '' })
  }
}

watch(() => route.path, init)

async function saveOrUpdate() {
  saveBtnDisabled.value = true
  const valid = await categoryFormRef.value?.validate().catch(() => false)
  if (valid) {
    if (!category.id) {
      saveData()
    } else {
      updateData()
    }
  }
}

async function saveData() {
  const response = await api.save({ ...category })
  if (response.code) {
    ElMessage({ type: 'success', message: response.message })
    router.push({ path: '/product/category/list' })
  }
}

async function updateData() {
  const response = await api.updateById({ ...category })
  if (response.code) {
    ElMessage({ type: 'success', message: response.message })
    router.push({ path: '/product/category/list' })
  }
}

function back() {
  router.push({ path: '/product/category/list' })
}

async function fetchDataById(id: string) {
  const response = await api.getById(id)
  Object.assign(category, response.data)
}

onMounted(init)
</script>

<template>
  <div class="app-container">
    <el-form ref="categoryFormRef" :model="category" :rules="validateRules" label-width="120px">
      <el-form-item label="分类名称" prop="name"><el-input v-model="category.name" /></el-form-item>
      <el-form-item label="排序" prop="sort"><el-input v-model="category.sort" /></el-form-item>
      <el-form-item>
        <el-button :disabled="saveBtnDisabled" type="primary" @click="saveOrUpdate">保存</el-button>
        <el-button @click="back">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
