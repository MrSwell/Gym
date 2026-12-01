import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '@/views/HomeView.vue'
import UsersView from '@/views/UsersView.vue'
import PlansView from '@/views/PlansView.vue'

const routes = [
  {
    path: '/',
    name: 'home',
    component: HomeView,
    meta: { title: 'GYM PRO — Sistema de Gestión' }
  },
  {
    path: '/users',
    name: 'users',
    component: UsersView,
    meta: { title: 'Gestión de Afiliados' }
  },
  {
    path: '/plans',
    name: 'plans',
    component: PlansView,
    meta: { title: 'Planes de Membresía' }
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

export default router
