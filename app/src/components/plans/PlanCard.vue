<template>
  <article
    class="bg-zinc-900/90 rounded-2xl p-6 border transition-all flex flex-col justify-between relative shadow-lg hover:border-[#D4AF37]/50"
    :class="plan.name === 'MONTHLY'
      ? 'border-[#D4AF37]/40 shadow-sm'
      : 'border-zinc-800'"
  >
    <span
      v-if="plan.name === 'MONTHLY'"
      class="absolute top-0 right-0 bg-[#D4AF37] text-zinc-950 text-[10px] uppercase font-black px-3 py-1 rounded-bl-xl tracking-wider shadow-sm"
    >
      Popular
    </span>

    <div>
      <header class="flex items-center justify-between mb-3">
        <h2 class="text-lg font-bold uppercase tracking-tight text-white">
          {{ formatPlanTitle(plan.name) }}
        </h2>
        <span
          class="inline-flex items-center px-2 py-0.5 rounded text-[10px] font-bold uppercase tracking-wider"
          :class="plan.active ? 'bg-zinc-950 text-[#DFBA73] border border-[#D4AF37]/30' : 'bg-zinc-800 text-zinc-500'"
        >
          {{ plan.active ? 'Activo' : 'Inactivo' }}
        </span>
      </header>

      <p class="text-xs text-zinc-400 mb-5 leading-relaxed">
        {{ getPlanDescription(plan.name) }}
      </p>

      <!-- Precio con elemento semántico <data> -->
      <section class="mb-5 pb-5 border-b border-zinc-800">
        <data :value="plan.price" class="text-3xl font-black text-white tracking-tight font-mono block">
          ${{ Number(plan.price).toLocaleString('es-CO') }}
        </data>
        <span class="text-[10px] font-semibold tracking-widest uppercase text-zinc-500">Tarifa fija COP</span>
      </section>

      <!-- Lista de Beneficios con <ul> y <li> -->
      <ul class="space-y-2.5 text-xs text-zinc-300">
        <li class="flex items-center space-x-2">
          <svg class="w-4 h-4 text-[#D4AF37] shrink-0" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2.5" aria-hidden="true">
            <path stroke-linecap="round" stroke-linejoin="round" d="M5 13l4 4L19 7" />
          </svg>
          <span>Acceso total a zonas de fuerza y cardio</span>
        </li>
        <li class="flex items-center space-x-2">
          <svg class="w-4 h-4 text-[#D4AF37] shrink-0" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2.5" aria-hidden="true">
            <path stroke-linecap="round" stroke-linejoin="round" d="M5 13l4 4L19 7" />
          </svg>
          <span>Zona de lockers y vestidores privados</span>
        </li>
        <li v-if="plan.name === 'MONTHLY' || plan.name === 'YEARLY'" class="flex items-center space-x-2">
          <svg class="w-4 h-4 text-[#D4AF37] shrink-0" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2.5" aria-hidden="true">
            <path stroke-linecap="round" stroke-linejoin="round" d="M5 13l4 4L19 7" />
          </svg>
          <strong class="font-bold text-white">Evaluación física y rutina personalizada</strong>
        </li>
      </ul>
    </div>

    <footer class="mt-6 pt-4 border-t border-zinc-800">
      <small class="text-[10px] font-mono text-zinc-500 bg-zinc-950 px-2.5 py-1.5 rounded-lg block text-center border border-zinc-800/80">
        PLAN ID #{{ plan.id }} &bull; COD: {{ plan.name }}
      </small>
    </footer>
  </article>
</template>

<script setup>
defineProps({
  plan: { type: Object, required: true }
})

const formatPlanTitle = (name) => {
  const map = {
    DAY: 'Pase Día',
    BIWEEKLY: 'Plan Quincenal',
    MONTHLY: 'Plan Mensual',
    YEARLY: 'Membresía Anual'
  }
  return map[name] || name
}

const getPlanDescription = (name) => {
  const map = {
    DAY: 'Entrenamiento libre por 1 día completo con acceso general.',
    BIWEEKLY: '15 días continuos de entrenamiento con asesoría técnica.',
    MONTHLY: 'La suscripción estándar de 30 días preferida por los miembros.',
    YEARLY: 'Máxima dedicación anual con el mayor beneficio por mes.'
  }
  return map[name] || 'Membresía oficial de Olimpo Gym.'
}
</script>
