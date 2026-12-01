<template>
  <div class="space-y-8">
    <!-- Encabezado Semántico -->
    <header class="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4 border-b border-zinc-800 pb-6">
      <div>
        <h1 class="text-3xl font-black uppercase tracking-tight text-white flex items-center space-x-3">
          <span class="w-3 h-3 rounded-full bg-[#D4AF37]" aria-hidden="true"></span>
          <span>Membresías — Olimpo Gym</span>
        </h1>
        <p class="text-xs text-zinc-400 mt-1">
          Planes de acceso oficiales diseñados para adaptarse a tus metas de entrenamiento.
        </p>
      </div>

      <button
        @click="fetchPlans"
        :disabled="loading"
        class="inline-flex items-center space-x-2 px-4 py-2.5 rounded-xl bg-zinc-900 border border-zinc-700 hover:border-[#D4AF37] text-zinc-300 hover:text-white text-xs font-bold uppercase tracking-wider transition cursor-pointer self-start sm:self-auto"
      >
        <svg class="w-4 h-4 text-[#D4AF37]" :class="{ 'animate-spin': loading }" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
          <path stroke-linecap="round" stroke-linejoin="round" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
        </svg>
        <span>Actualizar Planes</span>
      </button>
    </header>

    <!-- Alertas -->
    <NotificationAlert
      v-if="errorMessage"
      :message="errorMessage"
      type="error"
      @close="errorMessage = ''"
    />

    <!-- Estado cargando con aria-live -->
    <aside v-if="loading" role="status" aria-live="polite" class="py-20 text-center">
      <div class="inline-flex items-center space-x-3 text-zinc-400">
        <svg class="animate-spin h-6 w-6 text-[#D4AF37]" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
          <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8v8H4z"></path>
        </svg>
        <span class="text-xs font-bold uppercase tracking-wider">Cargando tarifas...</span>
      </div>
    </aside>

    <!-- Sección de Planes Semántica -->
    <section v-else aria-label="Listado de membresías" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
      <PlanCard
        v-for="plan in plans"
        :key="plan.id"
        :plan="plan"
      />
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { planService } from '@/api/planService'
import PlanCard from '@/components/plans/PlanCard.vue'
import NotificationAlert from '@/components/common/NotificationAlert.vue'

const plans = ref([])
const loading = ref(false)
const errorMessage = ref('')

const fetchPlans = async () => {
  loading.value = true
  errorMessage.value = ''
  try {
    plans.value = await planService.getAll()
  } catch (error) {
    errorMessage.value = error.message
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  fetchPlans()
})
</script>
