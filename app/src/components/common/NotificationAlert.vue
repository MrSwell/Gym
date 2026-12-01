<template>
  <aside
    v-if="message"
    role="status"
    aria-live="polite"
    class="rounded-2xl p-4 border flex items-start justify-between shadow-lg transition-all"
    :class="alertStyles"
  >
    <div class="flex items-start space-x-3">
      <svg v-if="type === 'success'" class="w-5 h-5 text-emerald-400 mt-0.5 shrink-0" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
        <path stroke-linecap="round" stroke-linejoin="round" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
      </svg>
      <svg v-else-if="type === 'error'" class="w-5 h-5 text-rose-400 mt-0.5 shrink-0" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
        <path stroke-linecap="round" stroke-linejoin="round" d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
      </svg>
      <svg v-else class="w-5 h-5 text-[#D4AF37] mt-0.5 shrink-0" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
        <path stroke-linecap="round" stroke-linejoin="round" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
      </svg>

      <p class="text-xs font-semibold leading-relaxed text-zinc-100 m-0">{{ message }}</p>
    </div>

    <button
      type="button"
      @click="$emit('close')"
      class="text-zinc-400 hover:text-white ml-4 focus:outline-none cursor-pointer"
      aria-label="Cerrar notificación"
    >
      <svg class="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
        <path stroke-linecap="round" stroke-linejoin="round" d="M6 18L18 6M6 6l12 12" />
      </svg>
    </button>
  </aside>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  message: { type: String, default: '' },
  type: { type: String, default: 'info' }
})

defineEmits(['close'])

const alertStyles = computed(() => {
  if (props.type === 'success') {
    return 'bg-emerald-950/80 border-emerald-800 text-emerald-200'
  }
  if (props.type === 'error') {
    return 'bg-rose-950/80 border-rose-800 text-rose-200'
  }
  return 'bg-zinc-900 border-[#D4AF37]/40 text-amber-200'
})
</script>
