import axios from 'axios'
const api = axios.create({ baseURL: import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api' })
export function setCredentials(username, password) {
  api.defaults.auth = { username, password }
  localStorage.setItem('erpUser', username)
  localStorage.setItem('erpPass', password)
}
export function clearCredentials() {
  delete api.defaults.auth
  localStorage.removeItem('erpUser')
  localStorage.removeItem('erpPass')
}
const savedUser = localStorage.getItem('erpUser')
const savedPass = localStorage.getItem('erpPass')
if (savedUser && savedPass) api.defaults.auth = { username: savedUser, password: savedPass }
export default api
