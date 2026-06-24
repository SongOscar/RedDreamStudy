import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login as apiLogin, getUserInfo } from '../api'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(null)

  async function loginAction(credentials) {
    const res = await apiLogin(credentials)
    token.value = res.data.token
    localStorage.setItem('token', res.data.token)
    userInfo.value = res.data
    return res
  }

  async function fetchUserInfo() {
    if (!token.value) return
    const res = await getUserInfo()
    userInfo.value = res.data
  }

  function logout() {
    token.value = ''
    userInfo.value = null
    localStorage.removeItem('token')
  }

  return { token, userInfo, loginAction, fetchUserInfo, logout }
})
