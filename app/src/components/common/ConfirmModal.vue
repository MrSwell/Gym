<template>
  <div
    v-if="isOpen"
    role="alertdialog"
    aria-modal="true"
    aria-labelledby="confirm-modal-title"
    class="fixed inset-0 z-50 flex items-center justify-center p-4 bg-zinc-950/85 backdrop-blur-sm"
  >
    <article class="bg-zinc-900 rounded-3xl max-w-md w-full p-6 sm:p-8 border border-zinc-800 shadow-2xl">
      <header class="flex items-center space-x-3 text-rose-400 mb-4">
        <div class="w-10 h-10 rounded-xl bg-rose-500/10 border border-rose-500/30 flex items-center justify-center shrink-0" aria-hidden="true">
          <svg class="w-5 h-5 text-rose-400" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2">
            <path stroke-linecap="round" stroke-linejoin="round" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
          </svg>
        </div>
        <h2 id="confirm-modal-title" class="text-lg font-black uppercase tracking-tight text-white">{{ title }}</h2>
      </header>

      <p class="text-xs text-zinc-400 mb-6 leading-relaxed">
        {{ message }}
      </p>

      <footer class="flex justify-end space-x-3">
        <button
          type="button"
          @click="$emit('cancel')"
          :disabled="loading"
          class="px-4 py-2.5 rounded-xl bg-zinc-800 hover:bg-zinc-700 text-zinc-300 text-xs font-bold uppercase tracking-wider transition cursor-pointer"
        >
          Cancelar
        </button>
        <button
          type="button"
          @click="$emit('confirm')"
          :disabled="loading"
          class="px-5 py-2.5 rounded-xl bg-rose-600 hover:bg-rose-500 text-white text-xs font-black uppercase tracking-wider shadow-lg shadow-rose-600/20 transition flex items-center space-x-2 cursor-pointer disabled:opacity-50"
        >
          <span v-if="loading">Eliminando...</span>
          <span v-else>{{ confirmText }}</span>
        </button>
      </footer>
    </article>
  </div>
</template>

<script setup>
defineProps({
  isOpen: { type: Boolean, default: false },
  title: { type: String, default: '¿Confirmar acción?' },
  message: { type: String, default: '¿Estás seguro de que deseas continuar?' },
  confirmText: { type: String, default: 'Eliminar' },
  loading: { type: Boolean, default: false }
})

defineEmits(['confirm', 'cancel'])
</script>
