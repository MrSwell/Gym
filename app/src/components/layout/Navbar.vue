<template>
  <nav class="bg-zinc-950/95 border-b border-zinc-800/90 backdrop-blur-md sticky top-0 z-30">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
      <div class="flex items-center justify-between h-20">
        <!-- Logo Olimpo Gym con Emblema del Coliseo Romano -->
        <router-link to="/" class="flex items-center space-x-3.5 group py-1">
          <!-- Emblema Coliseo Romano en Oro Champagne -->
          <div class="w-10 h-10 rounded-xl bg-zinc-900 border border-[#D4AF37]/35 flex items-center justify-center p-1.5 shadow-sm group-hover:border-[#D4AF37]/60 transition-colors shrink-0">
            <svg class="w-full h-full text-[#D4AF37]" viewBox="0 0 64 64" fill="currentColor" aria-hidden="true">
              <path d="M10 50h44v3H10z" />
              <path d="M12 47h40v2H12z" opacity="0.8" />
              <path d="M14 45V36h3.5v9h2v-9h4v9h2v-9h4v9h2v-9h4v9h2v-9h4v9h2v-9H50v9h2v-9.5c0-.8-.7-1.5-1.5-1.5h-37c-.8 0-1.5.7-1.5 1.5V45h2z" />
              <path d="M14 33V25h3.5v8h2v-8h4v8h2v-8h4v8h2v-8h4v8h2v-8h4v8h2v-8H47c.6 0 1 .4 1 1v7h2z" />
              <path d="M14 23V14c0-.6.4-1 1-1h15c.6 0 1 .4 1 1v4h6c.6 0 1 .4 1 1v4h3v-2c0-.6.4-1 1-1h2v3h6v-1.5c0-.8-.7-1.5-1.5-1.5h-5.5v-2h-3v-3h-7v-3c0-.6-.4-1-1-1H14c-1.1 0-2 .9-2 2v13h2z" />
            </svg>
          </div>

          <div class="flex flex-col">
            <div class="flex items-baseline space-x-1.5">
              <span class="text-2xl font-black tracking-[0.18em] uppercase text-white group-hover:text-zinc-200 transition-colors">
                OLIMPO
              </span>
              <span class="text-xl font-bold tracking-[0.2em] uppercase text-[#D4AF37]">
                GYM
              </span>
            </div>
            <span class="text-[9px] font-semibold tracking-[0.28em] uppercase text-zinc-500 group-hover:text-zinc-400 transition-colors">
              Fitness & Strength Club
            </span>
          </div>
        </router-link>

        <!-- Navegación Principal -->
        <div class="hidden md:flex items-center space-x-1 bg-zinc-900/90 p-1.5 rounded-xl border border-zinc-800">
          <router-link
            to="/"
            class="px-4 py-2 rounded-lg text-xs font-bold uppercase tracking-wider transition-all"
            :class="$route.path === '/'
              ? 'bg-[#D4AF37] text-zinc-950 shadow-sm'
              : 'text-zinc-400 hover:text-white hover:bg-zinc-800/60'"
          >
            Inicio
          </router-link>

          <router-link
            to="/users"
            class="px-4 py-2 rounded-lg text-xs font-bold uppercase tracking-wider transition-all"
            :class="$route.path.startsWith('/users')
              ? 'bg-[#D4AF37] text-zinc-950 shadow-sm'
              : 'text-zinc-400 hover:text-white hover:bg-zinc-800/60'"
          >
            Recepción
          </router-link>

          <router-link
            to="/plans"
            class="px-4 py-2 rounded-lg text-xs font-bold uppercase tracking-wider transition-all"
            :class="$route.path.startsWith('/plans')
              ? 'bg-[#D4AF37] text-zinc-950 shadow-sm'
              : 'text-zinc-400 hover:text-white hover:bg-zinc-800/60'"
          >
            Membresías
          </router-link>
        </div>

        <!-- Botón de Acción Rápida -->
        <div class="flex items-center space-x-3">
          <router-link
            to="/users"
            class="hidden sm:inline-flex items-center space-x-2 px-4 py-2 rounded-lg border border-[#D4AF37]/50 bg-[#D4AF37]/10 text-[#DFBA73] hover:bg-[#D4AF37] hover:text-zinc-950 text-xs font-bold uppercase tracking-wider transition-all cursor-pointer"
          >
            <svg class="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor" stroke-width="2.5" aria-hidden="true">
              <path stroke-linecap="round" stroke-linejoin="round" d="M12 4v16m8-8H4" />
            </svg>
            <span>Inscribir</span>
          </router-link>
        </div>
      </div>

      <!-- Navegación móvil -->
      <div class="flex md:hidden border-t border-zinc-800/80 py-2.5 justify-around text-xs font-bold uppercase tracking-wider">
        <router-link
          to="/"
          class="px-3 py-1.5 rounded-lg"
          :class="$route.path === '/' ? 'text-[#D4AF37] font-black' : 'text-zinc-400'"
        >
          Inicio
        </router-link>
        <router-link
          to="/users"
          class="px-3 py-1.5 rounded-lg"
          :class="$route.path.startsWith('/users') ? 'text-[#D4AF37] font-black' : 'text-zinc-400'"
        >
          Recepción
        </router-link>
        <router-link
          to="/plans"
          class="px-3 py-1.5 rounded-lg"
          :class="$route.path.startsWith('/plans') ? 'text-[#D4AF37] font-black' : 'text-zinc-400'"
        >
          Membresías
        </router-link>
      </div>
    </div>
  </nav>
</template>
