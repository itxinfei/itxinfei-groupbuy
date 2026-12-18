<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：登录页（Vue 3 + Element Plus）
 */
import { useRouter, useRoute } from 'vue-router'
import { ref, watch, nextTick } from 'vue'
import { validUsername } from '@/utils/validate'
import { useUserStore } from '@/stores'

defineOptions({ name: 'Login' })

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const loginForm = ref({ username: 'admin', password: '111111' })
const loading = ref(false)
const passwordType = ref('password')
const redirect = ref<string | undefined>(undefined)

watch(
  () => route.query,
  (q) => { redirect.value = (q as any).redirect },
  { immediate: true }
)

function showPwd() {
  passwordType.value = passwordType.value === 'password' ? '' : 'password'
  nextTick(() => {
    const el = document.querySelector('input[name="password"]') as HTMLInputElement
    el?.focus()
  })
}

const loginRules = {
  username: [{ required: true, trigger: 'blur', validator: (_r: any, v: string, cb: any) => validUsername(v) ? cb() : cb(new Error('Please enter the correct user name')) }],
  password: [{ required: true, trigger: 'blur', validator: (_r: any, v: string, cb: any) => v.length >= 6 ? cb() : cb(new Error('The password can not be less than 6 digits')) }]
}

async function handleLogin() {
  const formEl = document.querySelector('.login-form') as any
  // 使用 ref 方式校验
  loading.value = true
  try {
    await userStore.loginAction(loginForm.value)
    router.push({ path: redirect.value || '/' })
  } catch {
    // ignore
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="login-container">
    <el-form :model="loginForm" :rules="loginRules" class="login-form" label-position="left">
      <div class="title-container">
        <h3 class="title">心飞团购平台管理端</h3>
      </div>
      <el-form-item prop="username">
        <span class="svg-container">
          <svg-icon icon-class="user" />
        </span>
        <el-input v-model="loginForm.username" placeholder="Username" name="username" type="text" tabindex="1" />
      </el-form-item>
      <el-form-item prop="password">
        <span class="svg-container">
          <svg-icon icon-class="password" />
        </span>
        <el-input :key="passwordType" v-model="loginForm.password" :type="passwordType" placeholder="Password" name="password" tabindex="2" @keyup.enter="handleLogin" />
        <span class="show-pwd" @click="showPwd">
          <svg-icon :icon-class="passwordType === 'password' ? 'eye' : 'eye-open'" />
        </span>
      </el-form-item>
      <el-button :loading="loading" type="primary" class="login-btn" @click.prevent="handleLogin">Login</el-button>
    </el-form>
  </div>
</template>

<style lang="scss" scoped>
$bg: #2d3a4b;
$dark-gray: #889aa4;
$light-gray: #eee;

.login-container {
  min-height: 100%;
  width: 100%;
  background-color: $bg;
  overflow: hidden;
  .login-form {
    position: relative;
    width: 520px;
    max-width: 100%;
    padding: 160px 35px 0;
    margin: 0 auto;
    overflow: hidden;
  }
  .login-btn {
    width: 100%;
    margin-bottom: 30px;
  }
  .svg-container {
    padding: 6px 5px 6px 15px;
    color: $dark-gray;
    vertical-align: middle;
    width: 30px;
    display: inline-block;
  }
  .title-container {
    position: relative;
    .title {
      font-size: 26px;
      color: $light-gray;
      margin: 0 auto 40px auto;
      text-align: center;
      font-weight: bold;
    }
  }
  .show-pwd {
    position: absolute;
    right: 10px;
    top: 7px;
    font-size: 16px;
    color: $dark-gray;
    cursor: pointer;
    user-select: none;
  }
}
</style>
