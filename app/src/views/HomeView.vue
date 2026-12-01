<template>
  <div class="space-y-16 py-4">
    <!-- Hero Principal Olimpo Gym -->
    <header class="relative overflow-hidden rounded-3xl bg-zinc-900/90 border border-zinc-800 p-8 sm:p-12 lg:p-16 shadow-2xl">
      <div class="relative z-10 max-w-3xl space-y-6">
        <p class="inline-flex items-center space-x-2 px-3 py-1 rounded-md bg-zinc-950 border border-zinc-800 text-xs font-semibold text-zinc-300">
          <span class="w-1.5 h-1.5 rounded-full bg-[#D4AF37]" aria-hidden="true"></span>
          <span class="tracking-widest uppercase text-[11px] font-bold text-zinc-300">Centro de Alto Rendimiento</span>
        </p>

        <h1 class="text-4xl sm:text-5xl lg:text-6xl font-black tracking-tight text-white uppercase leading-none">
          Forja Tu Mejor Versión en <span class="text-[#D4AF37]">Olimpo Gym</span>
        </h1>

        <p class="text-base sm:text-lg text-zinc-300 leading-relaxed max-w-2xl">
          Instalaciones de alto nivel, equipamiento profesional de musculación y planes adaptados a tu disciplina. Administra afiliaciones y consulta el estado de tus miembros en recepción de forma ágil y precisa.
        </p>

        <nav aria-label="Acciones principales" class="flex flex-wrap items-center gap-4 pt-2">
          <router-link
            to="/users"
            class="px-6 py-3.5 rounded-xl bg-[#D4AF37] hover:bg-[#c49f30] text-zinc-950 text-xs font-black uppercase tracking-wider transition-all shadow-md hover:shadow-lg cursor-pointer flex items-center space-x-2"
          >
            <span>Ir a Recepción</span>
            <svg class="w-4 h-4 text-zinc-950 stroke-[3]" fill="none" viewBox="0 0 24 24" stroke="currentColor" aria-hidden="true">
              <path stroke-linecap="round" stroke-linejoin="round" d="M14 5l7 7m0 0l-7 7m7-7H3" />
            </svg>
          </router-link>

          <router-link
            to="/plans"
            class="px-6 py-3.5 rounded-xl bg-zinc-950 hover:bg-zinc-800 border border-zinc-700 text-zinc-200 text-xs font-bold uppercase tracking-wider transition-all cursor-pointer"
          >
            Ver Tarifas y Membresías
          </router-link>
        </nav>
      </div>
    </header>

    <!-- Hub de Operaciones: Separación Clara de Acciones -->
    <section aria-labelledby="modulos-heading" class="space-y-6">
      <header class="flex flex-col sm:flex-row sm:items-end justify-between gap-2 border-b border-zinc-800 pb-4">
        <div>
          <h2 id="modulos-heading" class="text-2xl font-black uppercase tracking-tight text-white">Gestión en Mostrador</h2>
          <p class="text-xs text-zinc-400 mt-1">Elige la tarea que necesitas realizar para el usuario.</p>
        </div>
        <span class="text-xs font-bold tracking-widest uppercase text-[#D4AF37]">Acciones Rápidas</span>
      </header>

      <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
        <!-- Tarjeta 1: Recepción de Afiliados -->
        <article class="rounded-2xl bg-zinc-900/80 border border-zinc-800 p-6 flex flex-col justify-between hover:border-[#D4AF37]/50 transition-all group shadow-md">
          <header class="space-y-3">
            <div class="flex items-center justify-between">
              <h3 class="text-lg font-bold text-white group-hover:text-[#D4AF37] transition-colors">Recepción de Afiliados</h3>
              <span class="text-[10px] font-bold uppercase tracking-wider text-zinc-500 border border-zinc-800 px-2 py-0.5 rounded">Socios</span>
            </div>
            <p class="text-xs text-zinc-400 leading-relaxed">
              Inscribe nuevos miembros al gimnasio, actualiza sus datos de contacto, cambia su plan activo o realiza bajas de usuario.
            </p>
          </header>
          <footer>
            <router-link
              to="/users"
              class="mt-6 w-full py-2.5 rounded-xl bg-zinc-800 hover:bg-[#D4AF37] hover:text-zinc-950 text-zinc-200 text-xs font-bold uppercase tracking-wider text-center transition-all block"
            >
              Administrar Afiliados
            </router-link>
          </footer>
        </article>

        <!-- Tarjeta 2: Tarifas y Membresías -->
        <article class="rounded-2xl bg-zinc-900/80 border border-zinc-800 p-6 flex flex-col justify-between hover:border-[#D4AF37]/50 transition-all group shadow-md">
          <header class="space-y-3">
            <div class="flex items-center justify-between">
              <h3 class="text-lg font-bold text-white group-hover:text-[#D4AF37] transition-colors">Tarifas y Membresías</h3>
              <span class="text-[10px] font-bold uppercase tracking-wider text-zinc-500 border border-zinc-800 px-2 py-0.5 rounded">Precios</span>
            </div>
            <p class="text-xs text-zinc-400 leading-relaxed">
              Consulta las tarifas oficiales disponibles: Pase Día, Plan Quincenal, Mensualidad estándar y Anualidad completa.
            </p>
          </header>
          <footer>
            <router-link
              to="/plans"
              class="mt-6 w-full py-2.5 rounded-xl bg-zinc-800 hover:bg-[#D4AF37] hover:text-zinc-950 text-zinc-200 text-xs font-bold uppercase tracking-wider text-center transition-all block"
            >
              Consultar Tarifas
            </router-link>
          </footer>
        </article>

        <!-- Tarjeta 3: Verificación Rápida de Afiliado -->
        <article class="rounded-2xl bg-zinc-900/80 border border-zinc-800 p-6 flex flex-col justify-between shadow-md">
          <header class="space-y-3">
            <div class="flex items-center justify-between">
              <h3 class="text-lg font-bold text-white">Verificación en Mostrador</h3>
              <span class="text-[10px] font-bold uppercase tracking-wider bg-zinc-950 text-[#DFBA73] px-2 py-0.5 rounded border border-[#D4AF37]/30">
                Consulta Rápida
              </span>
            </div>
            <p class="text-xs text-zinc-400 leading-relaxed">
              Verifica al instante el plan y estado de un socio ingresando su número de documento.
            </p>
          </header>

          <search class="space-y-2 pt-2">
            <form @submit.prevent="handleQuickSearch" class="flex space-x-2">
              <label for="quick-doc" class="sr-only">Número de documento del afiliado</label>
              <input
                id="quick-doc"
                v-model.number="quickDocNumber"
                type="number"
                min="1"
                placeholder="Ej. 1019288334"
                class="flex-1 px-3 py-2 bg-zinc-950 border border-zinc-700/80 rounded-xl text-xs text-white placeholder-zinc-500 focus:outline-none focus:border-[#D4AF37] transition font-mono"
              />
              <button
                type="submit"
                :disabled="loadingQuickSearch || !quickDocNumber"
                class="px-3.5 py-2 rounded-xl bg-[#D4AF37] hover:bg-[#c49f30] text-zinc-950 font-bold text-xs uppercase tracking-wider transition disabled:opacity-40 cursor-pointer"
              >
                <span v-if="loadingQuickSearch">...</span>
                <span v-else>Buscar</span>
              </button>
            </form>

            <!-- Resultado semántico con <output> -->
            <output v-if="quickSearchResult" class="block p-3 bg-zinc-950 rounded-xl border border-zinc-800 text-xs space-y-1">
              <div class="flex items-center justify-between">
                <strong class="font-bold text-white">{{ quickSearchResult.name }}</strong>
                <span class="px-2 py-0.5 rounded text-[10px] font-bold uppercase bg-zinc-800 text-[#DFBA73] border border-zinc-700">
                  {{ quickSearchResult.membershipPlan?.name }}
                </span>
              </div>
              <div class="text-[11px] text-zinc-400 flex justify-between font-mono">
                <span>Doc: {{ quickSearchResult.documentNumber }}</span>
                <span>{{ quickSearchResult.age }} años</span>
              </div>
            </output>

            <p v-if="quickSearchError" role="alert" class="p-2.5 bg-rose-950/40 rounded-xl border border-rose-900/50 text-[11px] text-rose-300">
              {{ quickSearchError }}
            </p>
          </search>
        </article>
      </div>
    </section>

    <!-- Información del Gimnasio (Instalaciones y Horarios de Olimpo Gym) -->
    <section aria-labelledby="instalaciones-heading" class="rounded-3xl bg-zinc-900/70 border border-zinc-800 p-8 sm:p-10 space-y-8">
      <header class="flex flex-col sm:flex-row sm:items-center justify-between gap-2 border-b border-zinc-800/80 pb-4">
        <div>
          <h2 id="instalaciones-heading" class="text-xl font-bold uppercase tracking-tight text-white">Instalaciones & Servicios de Olimpo Gym</h2>
          <p class="text-xs text-zinc-400 mt-1">Todo lo que incluye el acceso para nuestros miembros.</p>
        </div>
        <address class="text-xs font-semibold text-zinc-400 not-italic">Sede Principal</address>
      </header>

      <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6 text-xs text-zinc-300">
        <article class="p-5 rounded-2xl bg-zinc-950/80 border border-zinc-800 space-y-2">
          <h3 class="text-white font-bold uppercase tracking-wider text-sm">Zona de Fuerza y Peso Libre</h3>
          <p class="text-zinc-400 leading-relaxed">
            Mancuernas de precisión hasta 50 kg, jaulas de sentadillas olímpicas, bancos regulables y máquinas de placas selectorizadas.
          </p>
        </article>

        <article class="p-5 rounded-2xl bg-zinc-950/80 border border-zinc-800 space-y-2">
          <h3 class="text-white font-bold uppercase tracking-wider text-sm">Área Cardiovascular</h3>
          <p class="text-zinc-400 leading-relaxed">
            Cintas de correr de alto rendimiento, elípticas ergonómicas, bicicletas estáticas y remos para acondicionamiento aeróbico.
          </p>
        </article>

        <article class="p-5 rounded-2xl bg-zinc-950/80 border border-zinc-800 space-y-2">
          <h3 class="text-white font-bold uppercase tracking-wider text-sm">Horarios de Entrenamiento</h3>
          <ul class="text-zinc-400 leading-relaxed space-y-1">
            <li>Lunes a Viernes: <time datetime="05:00">5:00 a.m.</time> – <time datetime="22:00">10:00 p.m.</time></li>
            <li>Sábados: <time datetime="06:00">6:00 a.m.</time> – <time datetime="18:00">6:00 p.m.</time></li>
            <li>Domingos y Festivos: <time datetime="07:00">7:00 a.m.</time> – <time datetime="14:00">2:00 p.m.</time></li>
          </ul>
        </article>

        <article class="p-5 rounded-2xl bg-zinc-950/80 border border-zinc-800 space-y-2">
          <h3 class="text-white font-bold uppercase tracking-wider text-sm">Vestidores & Asesoría</h3>
          <p class="text-zinc-400 leading-relaxed">
            Lockers personales con llave, duchas individuales con agua caliente, zona de hidratación y orientación técnica en sala.
          </p>
        </article>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { userService } from '@/api/userService'

const quickDocNumber = ref(null)
const loadingQuickSearch = ref(false)
const quickSearchResult = ref(null)
const quickSearchError = ref('')

const handleQuickSearch = async () => {
  if (!quickDocNumber.value) return
  loadingQuickSearch.value = true
  quickSearchResult.value = null
  quickSearchError.value = ''

  try {
    const data = await userService.getByDocument(quickDocNumber.value)
    quickSearchResult.value = data
  } catch (error) {
    quickSearchError.value = error.message
  } finally {
    loadingQuickSearch.value = false
  }
}
</script>
