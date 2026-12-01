<template>
  <div class="space-y-8">
    <!-- Encabezado de la Sección -->
    <header class="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4 border-b border-zinc-800 pb-6">
      <div>
        <h1 class="text-3xl font-black uppercase tracking-tight text-white flex items-center space-x-3">
          <span class="w-3 h-3 rounded-full bg-[#D4AF37]" aria-hidden="true"></span>
          <span>Afiliados — Olimpo Gym</span>
        </h1>
        <p class="text-xs text-zinc-400 mt-1">
          Control de ingresos, altas de nuevos miembros y cambio de planes de membresía.
        </p>
      </div>

      <button
        @click="openCreateModal"
        class="inline-flex items-center justify-center space-x-2 px-5 py-3 rounded-xl bg-[#D4AF37] hover:bg-[#c49f30] text-zinc-950 text-xs font-black uppercase tracking-wider transition-all shadow-md cursor-pointer self-start sm:self-auto"
      >
        <svg class="w-4 h-4 text-zinc-950 stroke-[3]" fill="none" viewBox="0 0 24 24" stroke="currentColor" aria-hidden="true">
          <path stroke-linecap="round" stroke-linejoin="round" d="M12 4v16m8-8H4" />
        </svg>
        <span>Nuevo Afiliado</span>
      </button>
    </header>

    <!-- Alertas de Notificación -->
    <NotificationAlert
      v-if="notification.message"
      :message="notification.message"
      :type="notification.type"
      @close="notification.message = ''"
    />

    <!-- Barra de Búsqueda y Filtros usando etiqueta semántica <search> -->
    <search class="bg-zinc-900/90 p-4 rounded-2xl border border-zinc-800 flex flex-col sm:flex-row items-center justify-between gap-4 shadow-md block">
      <form @submit.prevent class="relative w-full sm:w-96">
        <label for="users-search" class="sr-only">Buscar afiliados por documento, nombre o correo</label>
        <div class="absolute inset-y-0 left-0 pl-3.5 flex items-center pointer-events-none text-zinc-500" aria-hidden="true">
          <svg class="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2">
            <path stroke-linecap="round" stroke-linejoin="round" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
          </svg>
        </div>
        <input
          id="users-search"
          v-model="searchTerm"
          type="search"
          placeholder="Buscar por documento, nombre o correo..."
          class="w-full pl-10 pr-4 py-2.5 rounded-xl bg-zinc-950 border border-zinc-800 text-sm text-zinc-100 placeholder-zinc-500 focus:outline-none focus:border-[#D4AF37] transition"
        />
      </form>

      <div class="flex items-center space-x-3 self-end sm:self-center">
        <output class="text-xs font-semibold text-zinc-400">
          Total Afiliados: <strong class="text-white font-bold text-sm">{{ filteredUsers.length }}</strong>
        </output>
        <button
          @click="fetchUsers"
          :disabled="loadingUsers"
          class="p-2 rounded-xl bg-zinc-800 hover:bg-zinc-700 text-zinc-300 hover:text-white transition cursor-pointer"
          title="Recargar datos"
          aria-label="Recargar lista de afiliados"
        >
          <svg class="w-4 h-4" :class="{ 'animate-spin': loadingUsers }" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
            <path stroke-linecap="round" stroke-linejoin="round" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
          </svg>
        </button>
      </div>
    </search>

    <!-- Tabla Semántica de Afiliados -->
    <UserTable
      :users="filteredUsers"
      :loading="loadingUsers"
      @edit="openEditModal"
      @delete="openDeleteModal"
    />

    <!-- Modal de Crear / Editar -->
    <UserModalForm
      :is-open="isFormModalOpen"
      :user="selectedUser"
      :plans="plans"
      :loading="submitting"
      @save="handleSaveUser"
      @close="isFormModalOpen = false"
    />

    <!-- Modal de Confirmación de Eliminación -->
    <ConfirmModal
      :is-open="isDeleteModalOpen"
      :title="'Dar de Baja al Afiliado'"
      :message="`¿Confirmas la eliminación del afiliado ${userToDelete?.name} (Doc. ${userToDelete?.documentNumber})? Esta acción revocará su acceso a Olimpo Gym.`"
      :confirm-text="'Eliminar Afiliado'"
      :loading="submitting"
      @confirm="handleConfirmDelete"
      @cancel="isDeleteModalOpen = false"
    />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { userService } from '@/api/userService'
import { planService } from '@/api/planService'
import UserTable from '@/components/users/UserTable.vue'
import UserModalForm from '@/components/users/UserModalForm.vue'
import ConfirmModal from '@/components/common/ConfirmModal.vue'
import NotificationAlert from '@/components/common/NotificationAlert.vue'

const users = ref([])
const plans = ref([])
const searchTerm = ref('')
const loadingUsers = ref(false)
const submitting = ref(false)

const isFormModalOpen = ref(false)
const selectedUser = ref(null)

const isDeleteModalOpen = ref(false)
const userToDelete = ref(null)

const notification = ref({
  message: '',
  type: 'info'
})

const showNotification = (message, type = 'success') => {
  notification.value = { message, type }
  setTimeout(() => {
    if (notification.value.message === message) {
      notification.value.message = ''
    }
  }, 5000)
}

const fetchUsers = async () => {
  loadingUsers.value = true
  try {
    users.value = await userService.getAll()
  } catch (error) {
    showNotification(error.message, 'error')
  } finally {
    loadingUsers.value = false
  }
}

const fetchPlans = async () => {
  try {
    plans.value = await planService.getAll()
  } catch (error) {
    console.error('Error cargando planes:', error)
  }
}

const filteredUsers = computed(() => {
  if (!searchTerm.value.trim()) return users.value
  const term = searchTerm.value.toLowerCase()
  return users.value.filter((user) => {
    const docMatch = String(user.documentNumber).includes(term)
    const nameMatch = user.name?.toLowerCase().includes(term)
    const emailMatch = user.email?.toLowerCase().includes(term)
    return docMatch || nameMatch || emailMatch
  })
})

const openCreateModal = () => {
  selectedUser.value = null
  isFormModalOpen.value = true
}

const openEditModal = (user) => {
  selectedUser.value = { ...user }
  isFormModalOpen.value = true
}

const handleSaveUser = async ({ documentNumber, payload, isEditing }) => {
  submitting.value = true
  try {
    if (isEditing) {
      await userService.update(documentNumber, payload)
      showNotification('Afiliado actualizado con éxito.', 'success')
    } else {
      await userService.create(payload)
      showNotification('Afiliado inscrito satisfactoriamente en Olimpo Gym.', 'success')
    }
    isFormModalOpen.value = false
    await fetchUsers()
  } catch (error) {
    showNotification(error.message, 'error')
  } finally {
    submitting.value = false
  }
}

const openDeleteModal = (user) => {
  userToDelete.value = user
  isDeleteModalOpen.value = true
}

const handleConfirmDelete = async () => {
  if (!userToDelete.value) return
  submitting.value = true
  try {
    await userService.delete(userToDelete.value.documentNumber)
    showNotification(`Afiliado ${userToDelete.value.name} eliminado de Olimpo Gym.`, 'success')
    isDeleteModalOpen.value = false
    userToDelete.value = null
    await fetchUsers()
  } catch (error) {
    showNotification(error.message, 'error')
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  fetchUsers()
  fetchPlans()
})
</script>
