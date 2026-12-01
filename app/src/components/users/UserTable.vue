<template>
  <figure class="bg-zinc-900/90 rounded-2xl border border-zinc-800 overflow-hidden shadow-xl m-0">
    <div class="overflow-x-auto">
      <table class="w-full text-left border-collapse">
        <caption class="sr-only">Listado de afiliados activos en Olimpo Gym</caption>
        <thead>
          <tr class="bg-zinc-950/90 border-b border-zinc-800 text-[11px] font-bold uppercase tracking-wider text-zinc-400">
            <th scope="col" class="py-4 px-6">Documento</th>
            <th scope="col" class="py-4 px-6">Afiliado</th>
            <th scope="col" class="py-4 px-6">Correo</th>
            <th scope="col" class="py-4 px-6 text-center">Edad</th>
            <th scope="col" class="py-4 px-6">Membresía</th>
            <th scope="col" class="py-4 px-6 text-right">Acciones</th>
          </tr>
        </thead>
        <tbody class="divide-y divide-zinc-800/60 text-sm">
          <tr v-if="loading" class="text-center">
            <td colspan="6" class="py-16 text-zinc-400">
              <div class="flex items-center justify-center space-x-3">
                <svg class="animate-spin h-5 w-5 text-[#D4AF37]" viewBox="0 0 24 24" fill="none" aria-hidden="true">
                  <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                  <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8v8H4z"></path>
                </svg>
                <span class="text-xs font-semibold uppercase tracking-wider">Cargando socios...</span>
              </div>
            </td>
          </tr>

          <tr v-else-if="users.length === 0">
            <td colspan="6" class="py-16 text-center text-zinc-500">
              <div class="flex flex-col items-center justify-center space-y-3">
                <div class="w-12 h-12 rounded-2xl bg-zinc-950 border border-zinc-800 flex items-center justify-center text-zinc-600" aria-hidden="true">
                  <svg class="w-6 h-6" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2">
                    <path stroke-linecap="round" stroke-linejoin="round" d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4" />
                  </svg>
                </div>
                <strong class="font-bold text-zinc-300">No hay afiliados registrados</strong>
                <p class="text-xs text-zinc-500">Inscribe un nuevo socio con el botón superior.</p>
              </div>
            </td>
          </tr>

          <tr
            v-for="user in users"
            :key="user.documentNumber"
            class="hover:bg-zinc-800/40 transition-colors group"
          >
            <!-- Documento como encabezado de fila -->
            <th scope="row" class="py-4 px-6 font-mono font-semibold text-zinc-200">
              {{ user.documentNumber }}
            </th>

            <!-- Nombre -->
            <td class="py-4 px-6 font-medium text-white">
              {{ user.name }}
            </td>

            <!-- Correo -->
            <td class="py-4 px-6 text-zinc-400 font-mono text-xs">
              {{ user.email }}
            </td>

            <!-- Edad -->
            <td class="py-4 px-6 text-center text-zinc-300">
              {{ user.age }} años
            </td>

            <!-- Membresía -->
            <td class="py-4 px-6">
              <span
                class="inline-flex items-center px-2.5 py-1 rounded-md text-xs font-bold uppercase tracking-wider"
                :class="getPlanBadgeClass(user.membershipPlan?.name)"
              >
                {{ formatPlanName(user.membershipPlan?.name) }}
              </span>
            </td>

            <!-- Acciones -->
            <td class="py-4 px-6 text-right space-x-1.5">
              <button
                @click="$emit('edit', user)"
                class="p-2 rounded-lg text-zinc-400 hover:text-white hover:bg-zinc-800 transition cursor-pointer"
                title="Editar afiliado"
                :aria-label="`Editar datos de ${user.name}`"
              >
                <svg class="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
                  <path stroke-linecap="round" stroke-linejoin="round" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
                </svg>
              </button>

              <button
                @click="$emit('delete', user)"
                class="p-2 rounded-lg text-zinc-400 hover:text-rose-400 hover:bg-zinc-800 transition cursor-pointer"
                title="Eliminar afiliado"
                :aria-label="`Dar de baja a ${user.name}`"
              >
                <svg class="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
                  <path stroke-linecap="round" stroke-linejoin="round" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
                </svg>
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </figure>
</template>

<script setup>
defineProps({
  users: { type: Array, default: () => [] },
  loading: { type: Boolean, default: false }
})

defineEmits(['edit', 'delete'])

const formatPlanName = (name) => {
  const map = {
    DAY: 'Día',
    BIWEEKLY: 'Quincenal',
    MONTHLY: 'Mensual',
    YEARLY: 'Anual'
  }
  return map[name] || name || 'Sin Plan'
}

const getPlanBadgeClass = (name) => {
  switch (name) {
    case 'YEARLY':
      return 'bg-zinc-950 text-[#DFBA73] border border-[#D4AF37]/40'
    case 'MONTHLY':
      return 'bg-zinc-800 text-zinc-200 border border-zinc-700'
    case 'BIWEEKLY':
      return 'bg-zinc-900 text-zinc-300 border border-zinc-800'
    case 'DAY':
      return 'bg-zinc-950 text-zinc-400 border border-zinc-800'
    default:
      return 'bg-zinc-800 text-zinc-300'
  }
}
</script>
