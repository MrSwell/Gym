# Sistema de Gestión de Gimnasio — GYM PRO

Este proyecto está dividido en dos aplicaciones independientes:

```
gym/
├── backend/   # API REST con Spring Boot, Java 21, JPA/Hibernate y MySQL/H2
└── app/       # Frontend SPA con Vue 3, Vite, Tailwind CSS y Axios
```

---

## 1. Backend (Spring Boot)

La API provee los endpoints para la gestión de afiliados y planes de membresía.

### Requisitos
- Java 21 instalado (`java -version`).
- MySQL en ejecución con la base de datos `gym_db` (o usa H2 automáticamente en pruebas).

### Cómo iniciar el backend
Desde la raíz del proyecto:
```powershell
cd backend
.\mvnw.cmd spring-boot:run
```
*(En Linux/macOS o Git Bash: `./mvnw spring-boot:run`)*

* **URL base:** `http://localhost:8080/api`
* **Ejecutar pruebas automatizadas:**
  ```powershell
  cd backend
  .\mvnw.cmd test
  ```

---

## 2. Frontend (Vue 3 + Tailwind CSS + Axios)

Interfaz moderna y responsiva para la recepcionista del gimnasio.

### Requisitos
- Node.js v18+ y npm instalados.

### Cómo iniciar el frontend
Desde la raíz del proyecto en una nueva terminal:
```powershell
cd app
npm run dev
```

* **URL local:** `http://localhost:5173`
* Los llamados a `/api` se redirigen automáticamente mediante el proxy de Vite a `http://localhost:8080`.
* **Compilar para producción:**
  ```powershell
  cd app
  npm run build
  ```

---

## 3. Endpoints de la API

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/plans` | Lista los 4 planes por defecto (`DAY`, `BIWEEKLY`, `MONTHLY`, `YEARLY`) |
| `GET` | `/api/plans/{id}` | Obtiene el detalle de un plan |
| `GET` | `/api/users` | Lista todos los afiliados inscritos |
| `GET` | `/api/users/{documentNumber}` | Obtiene un afiliado por su documento |
| `POST` | `/api/users` | Inscribe un nuevo afiliado |
| `PUT` | `/api/users/{documentNumber}` | Actualiza datos y/o cambia la membresía |
| `DELETE` | `/api/users/{documentNumber}` | Elimina un afiliado |
