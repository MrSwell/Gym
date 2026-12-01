<template>
  <div
    v-if="isOpen"
    role="dialog"
    aria-modal="true"
    aria-labelledby="modal-form-title"
    class="fixed inset-0 z-50 flex items-center justify-center p-4 bg-zinc-950/85 backdrop-blur-sm"
  >
    <article class="bg-zinc-900 rounded-2xl max-w-lg w-full p-6 sm:p-8 border border-zinc-800 shadow-2xl relative">
      <!-- Encabezado Modal -->
      <header class="flex items-center justify-between border-b border-zinc-800 pb-5 mb-6">
        <div>
          <h2 id="modal-form-title" class="text-xl font-bold uppercase tracking-tight text-white">
            {{ isEditing ? 'Modificar Afiliado' : 'Inscribir Afiliado en Olimpo' }}
          </h2>
          <p class="text-xs text-zinc-400 mt-1">
            {{ isEditing ? 'Actualiza los datos del socio o cambia el plan asignado.' : 'Registra los datos para activar la membresía del nuevo socio.' }}
          </p>
        </div>
        <button
          type="button"
          @click="$emit('close')"
          class="text-zinc-500 hover:text-white p-2 rounded-lg hover:bg-zinc-800 transition cursor-pointer"
          aria-label="Cerrar modal"
        >
          <svg class="w-5 h-5" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2" aria-hidden="true">
            <path stroke-linecap="round" stroke-linejoin="round" d="M6 18L18 6M6 6l12 12" />
          </svg>
        </button>
      </header>

      <!-- Formulario con fieldset y labels enlazados -->
      <form @submit.prevent="handleSubmit" class="space-y-4">
        <fieldset class="space-y-4 border-0 p-0 m-0">
          <legend class="sr-only">Datos del afiliado de Olimpo Gym</legend>

          <!-- Número de Documento -->
          <div>
            <label for="doc-number-input" class="block text-xs font-bold uppercase tracking-wider text-zinc-300 mb-1.5">
              Número de Documento <span class="text-[#D4AF37]">*</span>
            </label>
            <input
              id="doc-number-input"
              v-model.number="form.documentNumber"
              type="number"
              min="1"
              required
              :disabled="isEditing"
              placeholder="Ej. 1019288334"
              class="w-full px-4 py-2.5 rounded-xl bg-zinc-950 border border-zinc-800 text-sm text-zinc-100 placeholder-zinc-600 focus:outline-none focus:border-[#D4AF37] transition disabled:opacity-50 disabled:cursor-not-allowed font-mono"
            />
            <small v-if="isEditing" class="text-[11px] text-zinc-500 mt-1 block">El número de documento no puede ser alterado.</small>
          </div>

          <!-- Nombre Completo -->
          <div>
            <label for="name-input" class="block text-xs font-bold uppercase tracking-wider text-zinc-300 mb-1.5">
              Nombre Completo <span class="text-[#D4AF37]">*</span>
            </label>
            <input
              id="name-input"
              v-model.trim="form.name"
              type="text"
              required
              placeholder="Ej. Rodrigo Ospina"
              class="w-full px-4 py-2.5 rounded-xl bg-zinc-950 border border-zinc-800 text-sm text-zinc-100 placeholder-zinc-600 focus:outline-none focus:border-[#D4AF37] transition"
            />
          </div>

          <!-- Correo y Edad -->
          <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
            <div>
              <label for="email-input" class="block text-xs font-bold uppercase tracking-wider text-zinc-300 mb-1.5">
                Correo Electrónico <span class="text-[#D4AF37]">*</span>
              </label>
              <input
                id="email-input"
                v-model.trim="form.email"
                type="email"
                required
                placeholder="socio@correo.com"
                class="w-full px-4 py-2.5 rounded-xl bg-zinc-950 border border-zinc-800 text-sm text-zinc-100 placeholder-zinc-600 focus:outline-none focus:border-[#D4AF37] transition font-mono text-xs"
              />
            </div>

            <div>
              <label for="age-input" class="block text-xs font-bold uppercase tracking-wider text-zinc-300 mb-1.5">
                Edad <span class="text-[#D4AF37]">*</span>
              </label>
              <input
                id="age-input"
                v-model.number="form.age"
                type="number"
                min="0"
                max="120"
                required
                placeholder="Ej. 26"
                class="w-full px-4 py-2.5 rounded-xl bg-zinc-950 border border-zinc-800 text-sm text-zinc-100 placeholder-zinc-600 focus:outline-none focus:border-[#D4AF37] transition"
              />
            </div>
          </div>

          <!-- Selector de Membresía -->
          <div>
            <label for="plan-select" class="block text-xs font-bold uppercase tracking-wider text-zinc-300 mb-1.5">
              Membresía Olimpo Gym <span class="text-[#D4AF37]">*</span>
            </label>
            <select
              id="plan-select"
              v-model.number="form.membershipPlanId"
              required
              class="w-full px-4 py-2.5 rounded-xl bg-zinc-950 border border-zinc-800 text-sm text-white font-medium focus:outline-none focus:border-[#D4AF37] transition cursor-pointer"
            >
              <option :value="null" disabled class="text-zinc-500">Seleccionar plan...</option>
              <option
                v-for="plan in plans"
                :key="plan.id"
                :value="plan.id"
                class="bg-zinc-900 text-zinc-100 py-1"
              >
                {{ plan.name }} — ${{ Number(plan.price).toLocaleString('es-CO') }} COP
              </option>
            </select>
          </div>
        </fieldset>

        <!-- Botones de Acción -->
        <footer class="flex justify-end space-x-3 pt-5 border-t border-zinc-800">
          <button
            type="button"
            @click="$emit('close')"
            :disabled="loading"
            class="px-4 py-2.5 rounded-xl bg-zinc-800 hover:bg-zinc-700 text-zinc-300 text-xs font-bold uppercase tracking-wider transition cursor-pointer"
          >
            Cancelar
          </button>

          <button
            type="submit"
            :disabled="loading"
            class="px-5 py-2.5 rounded-xl bg-[#D4AF37] hover:bg-[#c49f30] text-zinc-950 text-xs font-black uppercase tracking-wider shadow-sm transition flex items-center space-x-2 cursor-pointer disabled:opacity-50"
          >
            <svg v-if="loading" class="animate-spin h-4 w-4 text-zinc-950" viewBox="0 0 24 24" fill="none" aria-hidden="true">
              <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
              <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8v8H4z"></path>
            </svg>
            <span>{{ isEditing ? 'Guardar Cambios' : 'Completar Inscripción' }}</span>
          </button>
        </footer>
      </form>
    </article>
  </div>
</template>

<script setup>
import { reactive, watch, computed } from 'vue'

const props = defineProps({
  isOpen: { type: Boolean, default: false },
  user: { type: Object, default: null },
  plans: { type: Array, default: () => [] },
  loading: { type: Boolean, default: false }
})

const emit = defineEmits(['save', 'close'])

const isEditing = computed(() => !!props.user)

const form = reactive({
  documentNumber: null,
  name: '',
  email: '',
  age: null,
  membershipPlanId: null
})

watch(
  () => props.user,
  (newUser) => {
    if (newUser) {
      form.documentNumber = newUser.documentNumber
      form.name = newUser.name
      form.email = newUser.email
      form.age = newUser.age
      form.membershipPlanId = newUser.membershipPlan?.id || null
    } else {
      form.documentNumber = null
      form.name = ''
      form.email = ''
      form.age = null
      form.membershipPlanId = props.plans.length > 0 ? props.plans[0].id : null
    }
  },
  { immediate: true }
)

const handleSubmit = () => {
  const payload = {
    documentNumber: form.documentNumber,
    name: form.name,
    email: form.email,
    age: form.age,
    membershipPlan: {
      id: form.membershipPlanId
    }
  }
  emit('save', {
    documentNumber: form.documentNumber,
    payload,
    isEditing: isEditing.value
  })
}
</script>
