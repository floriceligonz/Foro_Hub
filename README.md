<div align="center">

# 💬 Foro Hub API

**API REST para la gestión de un foro de discusión**
Tópicos · Respuestas · Usuarios · Autenticación JWT

---

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.3-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-Auth0-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI_3-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

</div>

---

## 📋 Tabla de contenidos

- [Descripción](#-descripción)
- [Funcionalidades](#-funcionalidades)
- [Tecnologías](#-tecnologías)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Requisitos previos](#-requisitos-previos)
- [Configuración y ejecución](#-configuración-y-ejecución)
- [Autenticación](#-autenticación)
- [Endpoints](#-endpoints)
- [Guía de uso con ejemplos](#-guía-de-uso-con-ejemplos)
- [Base de datos](#-base-de-datos)
- [Documentación interactiva](#-documentación-interactiva)

---

## 📖 Descripción

**Foro Hub** es una API REST desarrollada con Spring Boot que permite la gestión completa de un foro de discusión. Los usuarios pueden registrarse, autenticarse y participar en conversaciones a través de tópicos y respuestas organizados por cursos.

La API utiliza **JWT (JSON Web Token)** para proteger sus recursos, garantizando que solo usuarios autenticados puedan interactuar con el contenido del foro.

---

## ✨ Funcionalidades

- ✅ Registro y autenticación de usuarios con JWT
- ✅ CRUD completo de tópicos del foro
- ✅ CRUD completo de respuestas por tópico
- ✅ CRUD completo de usuarios
- ✅ Filtrado de tópicos por curso y año
- ✅ Filtrado de respuestas por tópico
- ✅ Paginación en todos los listados
- ✅ Validación de datos con Bean Validation
- ✅ Prevención de tópicos duplicados
- ✅ Contraseñas encriptadas con BCrypt
- ✅ Migraciones de base de datos con Flyway
- ✅ Documentación interactiva con Swagger UI

---

## 🛠 Tecnologías

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 17 | Lenguaje principal |
| Spring Boot | 4.0.3 | Framework base |
| Spring Security | 4.0.3 | Autenticación y autorización |
| Spring Data JPA | 4.0.3 | Persistencia de datos |
| Auth0 Java JWT | 4.4.0 | Generación y validación de tokens JWT |
| MySQL | 8.0 | Base de datos relacional |
| Flyway | — | Migraciones de base de datos |
| Lombok | — | Reducción de código boilerplate |
| SpringDoc OpenAPI | 2.8.6 | Documentación Swagger UI |
| Bean Validation | — | Validación de datos de entrada |

---

## 📁 Estructura del proyecto

```
src/main/java/com/forohub/Foro_Hub/
│
├── controller/
│   ├── AutenticacionController.java   # POST /login
│   ├── TopicoController.java          # CRUD /topicos
│   ├── RespuestaController.java       # CRUD /respuestas
│   └── UsuarioController.java         # CRUD /usuarios
│
├── domain/
│   ├── topico/
│   │   ├── Topico.java
│   │   ├── TopicoRepository.java
│   │   ├── StatusTopico.java          # Enum: NO_RESPONDIDO, SOLUCIONADO...
│   │   └── Datos*.java                # DTOs de registro, actualización y respuesta
│   ├── respuesta/
│   │   ├── Respuesta.java
│   │   ├── RespuestaRepository.java
│   │   └── Datos*.java
│   ├── usuario/
│   │   ├── Usuario.java               # Implementa UserDetails
│   │   ├── UsuarioRepository.java
│   │   └── Datos*.java
│   ├── curso/
│   ├── perfil/
│   └── ValidacionException.java
│
└── infra/
    ├── security/
    │   ├── SecurityConfigurations.java  # Configuración de Spring Security
    │   ├── SecurityFilter.java          # Filtro JWT por request
    │   ├── TokenService.java            # Generación y validación de tokens
    │   ├── AutenticacionService.java    # UserDetailsService
    │   └── DatosJWTToken.java
    ├── exceptions/
    │   └── TratadorDeErrores.java       # Manejador global de excepciones
    └── springdoc/
        └── SpringDocConfiguration.java  # Configuración de Swagger UI
```

---

## ⚙ Requisitos previos

Antes de ejecutar el proyecto asegúrate de tener instalado:

- [JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [Maven 3.8+](https://maven.apache.org/download.cgi)
- [MySQL 8.0+](https://dev.mysql.com/downloads/mysql/)

---

## 🚀 Configuración y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/foro-hub.git
cd foro-hub
```

### 2. Crear la base de datos

```sql
CREATE DATABASE foro_hub;
```

### 3. Configurar variables de entorno

El proyecto usa las siguientes variables. Puedes configurarlas en tu sistema o modificar `application.properties`:

| Variable | Descripción | Valor por defecto |
|---|---|---|
| `DATASOURCE_URL` | URL de conexión MySQL | `jdbc:mysql://localhost/foro_hub` |
| `DATASOURCE_USERNAME` | Usuario de MySQL | `root` |
| `DATASOURCE_PASSWORD` | Contraseña de MySQL | `root` |
| `JWT_SECRET` | Clave secreta para firmar tokens | `foro-hub-secret-key-2024` |

> **Importante:** En producción, siempre define `JWT_SECRET` como variable de entorno con un valor seguro y aleatorio.

### 4. Ejecutar el proyecto

```bash
./mvnw spring-boot:run
```

Las migraciones de Flyway se ejecutan automáticamente al iniciar. La API queda disponible en:

```
http://localhost:8080
```

---

## 🔐 Autenticación

La API usa **JWT Bearer Token**. El flujo es:

```
1. POST /login  →  recibe { login, contrasena }
                →  devuelve { jwTtoken: "eyJhbGci..." }

2. Todos los demás endpoints  →  requieren el header:
   Authorization: Bearer eyJhbGci...
```

Los tokens tienen una validez de **2 horas**.

---

## 📡 Endpoints

### 🔓 Públicos (sin autenticación)

| Método | Endpoint | Descripción |
|---|---|---|
| `POST` | `/login` | Autenticar usuario y obtener JWT |
| `POST` | `/usuarios` | Registrar nuevo usuario |

---

### 💬 Tópicos — `/topicos`

> Todos requieren `Authorization: Bearer <token>`

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/topicos` | Listar tópicos (paginado, filtra por `?curso=` y `?anio=`) |
| `GET` | `/topicos/{id}` | Detalle de un tópico |
| `POST` | `/topicos` | Crear nuevo tópico |
| `PUT` | `/topicos/{id}` | Actualizar tópico |
| `DELETE` | `/topicos/{id}` | Eliminar tópico |

**Body para crear/actualizar tópico:**
```json
{
  "titulo": "¿Cómo usar Spring Security?",
  "mensaje": "Estoy intentando implementar JWT...",
  "autorId": 1,
  "cursoId": 2
}
```

---

### 💬 Respuestas — `/respuestas`

> Todos requieren `Authorization: Bearer <token>`

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/respuestas` | Listar respuestas (filtra por `?topicoId=`) |
| `GET` | `/respuestas/{id}` | Detalle de una respuesta |
| `POST` | `/respuestas` | Crear nueva respuesta |
| `PUT` | `/respuestas/{id}` | Actualizar respuesta |
| `DELETE` | `/respuestas/{id}` | Eliminar respuesta |

**Body para crear respuesta:**
```json
{
  "mensaje": "Puedes usar @EnableWebSecurity y configurar...",
  "topicoId": 1,
  "autorId": 1,
  "solucion": false
}
```

---

### 👤 Usuarios — `/usuarios`

> `GET`, `PUT`, `DELETE` requieren `Authorization: Bearer <token>`

| Método | Endpoint | Auth | Descripción |
|---|---|---|---|
| `POST` | `/usuarios` | No | Registrar usuario |
| `GET` | `/usuarios` | Sí | Listar usuarios (paginado) |
| `GET` | `/usuarios/{id}` | Sí | Detalle de usuario |
| `PUT` | `/usuarios/{id}` | Sí | Actualizar nombre/correo |
| `DELETE` | `/usuarios/{id}` | Sí | Eliminar usuario |

**Body para registrar usuario:**
```json
{
  "nombre": "Ana García",
  "correoElectronico": "ana@email.com",
  "login": "anagarcia",
  "contrasena": "MiContraseña123"
}
```

---

## 🧪 Guía de uso con ejemplos

Esta sección muestra el flujo completo de uso de la API desde cero, usando datos de ejemplo reales. Puedes seguir los pasos en orden con cualquier cliente HTTP (Postman, Insomnia, curl o Swagger UI).

---

### Paso 1 — Registrar un usuario

Antes de hacer cualquier cosa, necesitas una cuenta.

**Request:**
```http
POST http://localhost:8080/usuarios
Content-Type: application/json

{
  "nombre": "Carlos Ramírez",
  "correoElectronico": "carlos@forohub.com",
  "login": "carlosramirez",
  "contrasena": "Carlos2024!"
}
```

**Response `201 Created`:**
```json
{
  "id": 1,
  "nombre": "Carlos Ramírez",
  "correoElectronico": "carlos@forohub.com",
  "login": "carlosramirez"
}
```

> La contraseña se almacena encriptada con BCrypt. Nunca se devuelve en ningún response.

---

### Paso 2 — Iniciar sesión y obtener el token JWT

**Request:**
```http
POST http://localhost:8080/login
Content-Type: application/json

{
  "login": "carlosramirez",
  "contrasena": "Carlos2024!"
}
```

**Response `200 OK`:**
```json
{
  "jwTtoken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJBUEkgZm9yby5odWIiLCJzdWIiOiJjYXJsb3NyYW1pcmV6IiwiZXhwIjoxNzE2MDAwMDAwfQ.abc123..."
}
```

> Copia este token. Lo necesitarás en todos los pasos siguientes como header de autorización.

**Header a usar en todos los requests siguientes:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

### Paso 3 — Registrar datos iniciales en la base de datos

Para crear tópicos necesitas tener al menos un **curso** en la base de datos. Inserta datos de prueba directamente en MySQL:

```sql
-- Insertar cursos de ejemplo
INSERT INTO cursos (nombre, categoria) VALUES
  ('Spring Boot 3',       'BACK_END'),
  ('Java y POO',          'BACK_END'),
  ('React con TypeScript','FRONT_END'),
  ('MySQL avanzado',      'BASE_DE_DATOS');

-- Insertar un perfil base
INSERT INTO perfiles (nombre) VALUES ('USER');
```

---

### Paso 4 — Crear un tópico

**Request:**
```http
POST http://localhost:8080/topicos
Authorization: Bearer <tu_token>
Content-Type: application/json

{
  "titulo": "¿Cómo configurar Spring Security con JWT?",
  "mensaje": "Hola, estoy intentando implementar autenticación con JWT en Spring Boot 3 pero no logro que el filtro funcione correctamente. ¿Alguien puede ayudarme?",
  "autorId": 1,
  "cursoId": 1
}
```

**Response `201 Created`:**
```json
{
  "id": 1,
  "titulo": "¿Cómo configurar Spring Security con JWT?",
  "mensaje": "Hola, estoy intentando implementar autenticación con JWT en Spring Boot 3 pero no logro que el filtro funcione correctamente. ¿Alguien puede ayudarme?",
  "fechaCreacion": "2024-11-15T10:30:00",
  "status": "NO_RESPONDIDO",
  "autorNombre": "Carlos Ramírez",
  "cursoNombre": "Spring Boot 3"
}
```

> Si intentas crear un tópico con el mismo título y mensaje, la API devuelve `400 Bad Request`.

---

### Paso 5 — Listar tópicos

**Request — todos los tópicos:**
```http
GET http://localhost:8080/topicos
Authorization: Bearer <tu_token>
```

**Request — filtrar por curso:**
```http
GET http://localhost:8080/topicos?curso=Spring Boot 3
Authorization: Bearer <tu_token>
```

**Request — filtrar por año:**
```http
GET http://localhost:8080/topicos?anio=2024
Authorization: Bearer <tu_token>
```

**Request — combinar filtros con paginación:**
```http
GET http://localhost:8080/topicos?curso=Java y POO&anio=2024&page=0&size=5
Authorization: Bearer <tu_token>
```

**Response `200 OK`:**
```json
{
  "content": [
    {
      "id": 1,
      "titulo": "¿Cómo configurar Spring Security con JWT?",
      "mensaje": "Hola, estoy intentando implementar autenticación...",
      "fechaCreacion": "2024-11-15T10:30:00",
      "status": "NO_RESPONDIDO",
      "autorNombre": "Carlos Ramírez",
      "cursoNombre": "Spring Boot 3"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 10,
  "number": 0
}
```

---

### Paso 6 — Ver el detalle de un tópico

**Request:**
```http
GET http://localhost:8080/topicos/1
Authorization: Bearer <tu_token>
```

**Response `200 OK`:**
```json
{
  "id": 1,
  "titulo": "¿Cómo configurar Spring Security con JWT?",
  "mensaje": "Hola, estoy intentando implementar autenticación con JWT en Spring Boot 3 pero no logro que el filtro funcione correctamente. ¿Alguien puede ayudarme?",
  "fechaCreacion": "2024-11-15T10:30:00",
  "status": "NO_RESPONDIDO",
  "autorNombre": "Carlos Ramírez",
  "cursoNombre": "Spring Boot 3"
}
```

---

### Paso 7 — Responder un tópico

**Request:**
```http
POST http://localhost:8080/respuestas
Authorization: Bearer <tu_token>
Content-Type: application/json

{
  "mensaje": "Hola Carlos, el problema suele estar en el orden del filtro. Asegúrate de agregar tu SecurityFilter ANTES de UsernamePasswordAuthenticationFilter usando .addFilterBefore(). También verifica que el issuer en generarToken y getSubject sea exactamente el mismo string.",
  "topicoId": 1,
  "autorId": 1,
  "solucion": false
}
```

**Response `201 Created`:**
```json
{
  "id": 1,
  "mensaje": "Hola Carlos, el problema suele estar en el orden del filtro...",
  "topicoId": 1,
  "autorNombre": "Carlos Ramírez",
  "fechaCreacion": "2024-11-15T11:00:00",
  "solucion": false
}
```

---

### Paso 8 — Marcar una respuesta como solución

**Request:**
```http
PUT http://localhost:8080/respuestas/1
Authorization: Bearer <tu_token>
Content-Type: application/json

{
  "solucion": true
}
```

**Response `200 OK`:**
```json
{
  "id": 1,
  "mensaje": "Hola Carlos, el problema suele estar en el orden del filtro...",
  "topicoId": 1,
  "autorNombre": "Carlos Ramírez",
  "fechaCreacion": "2024-11-15T11:00:00",
  "solucion": true
}
```

---

### Paso 9 — Actualizar un tópico

**Request:**
```http
PUT http://localhost:8080/topicos/1
Authorization: Bearer <tu_token>
Content-Type: application/json

{
  "titulo": "¿Cómo configurar Spring Security con JWT? [RESUELTO]",
  "mensaje": "Hola, estoy intentando implementar autenticación con JWT en Spring Boot 3 pero no logro que el filtro funcione correctamente. ¿Alguien puede ayudarme?",
  "autorId": 1,
  "cursoId": 1
}
```

**Response `200 OK`:**
```json
{
  "id": 1,
  "titulo": "¿Cómo configurar Spring Security con JWT? [RESUELTO]",
  "mensaje": "Hola, estoy intentando implementar autenticación...",
  "fechaCreacion": "2024-11-15T10:30:00",
  "status": "NO_RESPONDIDO",
  "autorNombre": "Carlos Ramírez",
  "cursoNombre": "Spring Boot 3"
}
```

---

### Paso 10 — Listar respuestas de un tópico

**Request:**
```http
GET http://localhost:8080/respuestas?topicoId=1
Authorization: Bearer <tu_token>
```

**Response `200 OK`:**
```json
{
  "content": [
    {
      "id": 1,
      "mensaje": "Hola Carlos, el problema suele estar en el orden del filtro...",
      "topicoId": 1,
      "autorNombre": "Carlos Ramírez",
      "fechaCreacion": "2024-11-15T11:00:00",
      "solucion": true
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "size": 10,
  "number": 0
}
```

---

### Paso 11 — Actualizar perfil de usuario

**Request:**
```http
PUT http://localhost:8080/usuarios/1
Authorization: Bearer <tu_token>
Content-Type: application/json

{
  "nombre": "Carlos Ramírez López",
  "correoElectronico": "carlos.nuevo@forohub.com"
}
```

**Response `200 OK`:**
```json
{
  "id": 1,
  "nombre": "Carlos Ramírez López",
  "correoElectronico": "carlos.nuevo@forohub.com",
  "login": "carlosramirez"
}
```

---

### Paso 12 — Eliminar recursos

**Eliminar una respuesta:**
```http
DELETE http://localhost:8080/respuestas/1
Authorization: Bearer <tu_token>
```
**Response:** `204 No Content`

**Eliminar un tópico:**
```http
DELETE http://localhost:8080/topicos/1
Authorization: Bearer <tu_token>
```
**Response:** `204 No Content`

---

### Respuestas de error comunes

| Código | Situación | Ejemplo de respuesta |
|---|---|---|
| `400` | Campos obligatorios vacíos | `[{"campo": "titulo", "error": "must not be blank"}]` |
| `400` | Tópico duplicado | *(body vacío)* |
| `401` | Sin token o token inválido | *(body vacío)* |
| `403` | Token expirado | `"Token JWT invalido o expirado!"` |
| `404` | Recurso no encontrado | *(body vacío)* |

---

## 🗄 Base de datos

El esquema se genera automáticamente mediante **Flyway** con 7 migraciones:

```
V1 → perfiles
V2 → usuarios
V3 → usuarios_perfiles  (relación many-to-many)
V4 → cursos
V5 → topicos
V6 → respuestas
V7 → add login column to usuarios
```

**Diagrama de relaciones:**

```
perfiles ←──── usuarios_perfiles ────→ usuarios
                                           │
                              ┌────────────┤
                              │            │
                           topicos      respuestas
                              │            │
                           cursos       (autor)
```

---

## 📚 Documentación interactiva

Con la aplicación en ejecución, accede a la interfaz **Swagger UI**:

```
http://localhost:8080/swagger-ui.html
```

**Para probar endpoints protegidos desde Swagger:**

1. Ejecuta `POST /login` con tus credenciales
2. Copia el valor de `jwTtoken` del response
3. Haz clic en el botón **Authorize** 🔒 (esquina superior derecha)
4. Pega el token en el campo **Value** y confirma
5. Todos los endpoints quedan autorizados para la sesión

---

<div align="center">

Desarrollado con ❤️ usando Spring Boot · Challenge Alura Latam

</div>
