package com.example.gym.integration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// =====================================================================
// TEST DE INTEGRACIÓN: arranca el contexto COMPLETO de Spring Boot
// (con base de datos H2 en memoria, ver src/test/resources).
// Verifica que todas las piezas (controllers, servicios, repositorios,
// configuración) se ensamblan y levantan sin errores.
// =====================================================================
@SpringBootTest
class GymApplicationTests {

    @Test
    void contextLoads() {
    }
}
