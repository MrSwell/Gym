<template>
  <div class="min-h-screen bg-zinc-950 text-white flex flex-col font-sans">
    <!-- Navbar Olimpo Gym -->
    <Navbar />

    <!-- Área de Trabajo Principal -->
    <main class="flex-1 max-w-7xl w-full mx-auto px-4 sm:px-6 lg:px-8 py-8 sm:py-10">
      <router-view />
    </main>

    <!-- Footer Olimpo Gym -->
    <footer class="bg-zinc-950 border-t border-zinc-800/80 py-8 mt-auto">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 flex flex-col sm:flex-row items-center justify-between gap-4 text-xs text-zinc-500">
        <div class="flex items-center space-x-2">
          <span class="w-2 h-2 rounded-full bg-[#D4AF37]"></span>
          <span class="font-bold text-zinc-300 tracking-wider uppercase">OLIMPO GYM</span>
          <span>&copy; 2026 — Centro de Alto Rendimiento y Fuerza</span>
        </div>
        <div class="text-[11px] text-zinc-500 font-medium">
          Sistema de Recepción y Control de Membresías
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup>
import Navbar from '@/components/layout/Navbar.vue'
</script>
