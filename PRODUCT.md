# Product

<!-- impeccable:product-schema 1 -->

## Platform

web

## Users
Recepcionista de Olimpo Gym en el mostrador del gimnasio, atendiendo presencialmente a socios y prospectos. Requiere agilidad operativa para buscar rápidamente por documento, inscribir afiliados, actualizar datos y cambiar membresías en tiempo real sin esperas.

## Product Purpose
Proveer un sistema confiable, rápido y elegante para la administración de afiliados y la gestión de membresías de **Olimpo Gym**, garantizando la integridad de los datos, el cumplimiento estricto de las reglas del negocio y cero fricción en el día a día del mostrador.

## Positioning
Software ligero, modular y sobrio enfocado exclusivamente en la operativa de recepción de gimnasio. Desacoplado en backend robusto con Spring Boot y cliente web reactivo y fluido con Vue 3 y Tailwind CSS.

## Operating Context
Puestos de recepción en computadoras de escritorio o portátiles. El recepcionista atiende socios mientras consulta y registra datos mediante teclado y ratón. El backend corre en `http://localhost:8080` y el cliente frontend en `http://localhost:5173`.

## Capabilities and Constraints
- Gestión de afiliados: Registro (`documentNumber`, `name`, `email`, `age`, `membershipPlan`), listado general, búsqueda individual por documento, actualización de datos/plan y eliminación.
- Restricciones de integridad: El documento y el correo son únicos en la base de datos (HTTP 409 Conflict ante duplicados); la edad debe ser numérica no negativa (>= 0).
- Planes de membresía: 4 planes oficiales sembrados desde la base de datos (`DAY` - $7.000, `BIWEEKLY` - $30.000, `MONTHLY` - $65.000, `YEARLY` - $350.000). Todo afiliado debe contar obligatoriamente con un plan asignado.

## Brand Commitments
- Nombre oficial: **OLIMPO GYM** (Centro de Entrenamiento y Fuerza).
- Tono visual: Sobrio, maduro y elegante. Paleta profunda en carbón y obsidiana con detalles en oro champagne (`#D4AF37`), eliminando amarillos estridentes y logos recargados.
- Landing informativa para el usuario: Centrada en horarios, zonas de musculación y peso libre, servicios para socios y accesos directos de mostrador.

## Evidence on Hand
- Especificación de historias de usuario y criterios de aceptación en `backend/docs/TEST_PLAN.md`.
- Documentación de pruebas API y validaciones de errores en `backend/docs/POSTMAN_TESTING.md`.
- Sembrado inicial de planes en `backend/src/main/resources/data.sql`.
- Pruebas automatizadas unitarias, de integración, funcionales y de volumen en `backend/src/test/`.

## Product Principles
1. **Velocidad en mostrador:** Cualquier flujo crítico (inscribir, buscar por documento, cambiar membresía) debe completarse en pocos clics y segundos.
2. **Claridad sobre decoración:** Jerarquía visual limpia y sobria donde los datos clave (documento, plan actual, edad, correo) destaquen sin saturar la vista.
3. **Manejo preventivo y explícito de errores:** Notificaciones visuales claras e intuitivas ante validaciones o conflictos sin bloquear el trabajo.
4. **Desacoplamiento limpio:** Frontend y backend operan de forma independiente y modular vía API REST.

## Accessibility & Inclusion
- Alto contraste y tipografía legible para condiciones de iluminación variada en recepción.
- Navegación y formularios operables por teclado (foco visible y tabulación coherente).
- Estados de error, advertencia y éxito acompañados de texto e iconografía explícita.
