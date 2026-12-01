# Gym API — Pruebas con Postman

Guía paso a paso para probar la API desde Postman.

## 1. Arrancar el servidor Desde el proyecto `gym`, en la terminal ejecutar y esperar a que loggee `Started GymApplication`:
```shell
./mvnw spring-boot:run
```
Levanta el servidor con MySQL en db `gym_db` (configurada en `application.properties` + `.env`).

## 2. Crear la colección en Postman
1. Abrir Postman.
2. `New → HTTP Request`. Guardar la petición en una colección nueva llamada `Gym API`.
3. Recomendado crear dos carpetas: `users` y `plans`.

### Variable `base_url` (para no repetir localhost)
- En la colección `Gym API` → `Variables` → agregar:
  - `base_url` = `http://localhost:8080`
- Así cada endpoint se llama con `{{base_url}}/api/...`

## 3. Petición por petición
Las 4 configuraciones de planes (`membership_plan`) vienen precargadas por `data.sql`:
| id | name | price | active |
|----|---------|---------|--------|
| 1 | DAY | 7000 | true |
| 2 | BIWEEKLY | 30000 | true |
| 3 | MONTHLY | 65000 | true |
| 4 | YEARLY | 350000 | true |

### 3.1 Obtener los planes — GET `{{base_url}}/api/plans`
- `Send` → **200 OK** con un array de 4 planes.
- También existe `GET {{base_url}}/api/plans/3` para un plan por id (**200 OK**, o **404** si no existe).

## 4. Usuarios Deberá enviarse un JSON en el body. Este es un usuario de ejemplo con el plan `id=1` (DAY):
```json
{
  "documentNumber": 1019288334,
  "name": "John Perez",
  "email": "john.perez@mail.com",
  "age": 25,
  "membershipPlan": {
    "id": 1
  }
}
```
> ⚠️ `documentNumber` debe ser numérico (sin espacios ni guiones), `email` debe ser un email válido (único), `age` >= 0, y `membershipPlan.id` debe existir (1-4).

| Método | Endpoint | Descripción | Body | Respuesta correcta |
|---|---|---|---|---|
| POST | `{{base_url}}/api/users` | Crea un usuario | JSON del ejemplo | **201 Created** + el usuario |
| GET | `{{base_url}}/api/users` | Lista todos los usuarios | — | **200 OK** + array |
| GET | `{{base_url}}/api/users/{documentNumber}` | Busca por documento | — | **200 OK** + el usuario |
| PUT | `{{base_url}}/api/users/{documentNumber}` | Actualiza y/o cambia plan | JSON completo (plan por `id`) | **200 OK** + el usuario actualizado |
| DELETE | `{{base_url}}/api/users/{documentNumber}` | Elimina el usuario | — | **204 No Content** |

Compruebe primero en la BD que `users` esté vacía y confirme lo mismo con el GET. Después de cada actualización o creación, el GET por documento debe reflejar el cambio.

## 5. Asserts scripts en Postman
En la pestaña `Scripts` → `Post-response` de cada request, para hacer checks automáticos. Ejemplos:

- En **POST /api/users**:
```javascript
pm.test("Status code is 201", () => pm.response.code === 201);
pm.test("User has the plan attached", () => {
  const user = pm.response.json();
  pm.expect(user.membershipPlan).to.have.property("id", 1);
});
```
- En **GET /api/plans**:
```javascript
pm.test("Status code is 200", () => pm.response.code === 200);
pm.test("There are 4 default plans", () => {
  const plans = pm.response.json();
  pm.expect(plans.length).to.eql(4);
});
```
- En **PUT /api/users/{documentNumber}**:
```javascript
pm.test("Status code is 200", () => pm.response.code === 200);
pm.test("Age was updated", () => {
  pm.expect(pm.response.json().age).to.eql(26);
});
```
- En **DELETE /api/users/{documentNumber}**:
```javascript
pm.test("Status code is 204", () => pm.response.code === 204);
```

## 6. Probar los errores HTTP (valores límite)
### 6.1 Email válido y único
- Repetir el POST con el **mismo email** → devolverá **409 Conflict**.
- Repetir el POST con el **mismo documentNumber** → también devolverá **409 Conflict**.
### 6.2 Formato y NullChecks
- POST con email inválido (`"email": "no-es-email"`), o `age` negativo, o sin `name` → expulsará **400 Bad Request** (validación de la entidad).
### 6.3 Recursos inexistentes
- GET/PUT/DELETE sobre `{{base_url}}/api/users/99999` → **404 Not Found** (excepción ResourceNotFound).
- GET `{{base_url}}/api/plans/999` → **404 Not Found**.

### 6.4 Errores del PUT (cambiar la membresía)
En el PUT, `membershipPlan` es obligatorio en el body y se envía solo con el `id`:
- `"membershipPlan": {"id": 999}` (plan que no existe) → **404 Not Found**.
- `"membershipPlan": {}` (sin `id`) → **400 Bad Request**.
- Si todo es válido, la respuesta del PUT devuelve el plan **completo** (name, price, active), no solo el id.

## 7. (Opcional) Newman — correr la colección desde CLI
1. Instalar: `npm install -g newman`
2. Exportar la colección a `gym-api.postman_collection.json`.
3. Ejecutar:
```shell
newman run gym-api.postman_collection.json --env-var base_url=http://localhost:8080
```
Todos los asserts de los `Scripts` correrán por cada request.
