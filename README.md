<div align="center">

<img src="https://img.icons8.com/fluency/96/chat.png" width="96" alt="Foro Hub"/>

# Foro Hub API

> **Plataforma REST de foro de discusión con autenticación JWT**

<br/>

[![Java](https://img.shields.io/badge/Java-17-%23ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.3-%236DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring Security](https://img.shields.io/badge/Spring_Security-%236DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)](https://spring.io/projects/spring-security)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-%234479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![JWT](https://img.shields.io/badge/JWT-Auth0-%23000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)](https://jwt.io/)
[![Swagger](https://img.shields.io/badge/Swagger-OpenAPI_3-%2385EA2D?style=for-the-badge&logo=swagger&logoColor=black)](https://swagger.io/)
[![Flyway](https://img.shields.io/badge/Flyway-Migrations-%23CC0200?style=for-the-badge&logo=flyway&logoColor=white)](https://flywaydb.org/)

<br/>

[🚀 Comenzar](#-configuración-y-ejecución) &nbsp;·&nbsp;
[📡 Endpoints](#-endpoints) &nbsp;·&nbsp;
[🧪 Guía de uso](#-guía-de-uso-con-ejemplos) &nbsp;·&nbsp;
[📚 Swagger UI](#-documentación-interactiva)

</div>

<br/>

---

## 📋 Tabla de contenidos

- [📖 Descripción](#-descripción)
- [✨ Funcionalidades](#-funcionalidades)
- [🛠️ Tecnologías](#️-tecnologías)
- [📁 Estructura del proyecto](#-estructura-del-proyecto)
- [⚙️ Requisitos previos](#️-requisitos-previos)
- [🚀 Configuración y ejecución](#-configuración-y-ejecución)
- [🔐 Autenticación](#-autenticación)
- [📡 Endpoints](#-endpoints)
- [🧪 Guía de uso con ejemplos](#-guía-de-uso-con-ejemplos)
- [🗄️ Base de datos](#️-base-de-datos)
- [📚 Documentación interactiva](#-documentación-interactiva)

---

## 📖 Descripción

**Foro Hub** es una API REST construida con **Spring Boot** que gestiona un foro de discusión completo. Permite a los usuarios registrarse, autenticarse y participar en conversaciones mediante tópicos y respuestas, organizados por cursos.

Todos los recursos están protegidos con **JWT (JSON Web Token)** — solo usuarios autenticados pueden interactuar con el foro.

---

## ✨ Funcionalidades

<table>
<tr>
<td>

**🔐 Seguridad**
- ✅ Autenticación con JWT
- ✅ Contraseñas encriptadas (BCrypt)
- ✅ Filtro JWT por request
- ✅ Endpoints públicos configurables

</td>
<td>

**💬 Foro**
- ✅ CRUD de tópicos
- ✅ CRUD de respuestas
- ✅ CRUD de usuarios
- ✅ Prevención de tópicos duplicados

</td>
<td>

**⚙️ Calidad**
- ✅ Paginación en listados
- ✅ Filtros por curso y año
- ✅ Validación de datos
- ✅ Migraciones con Flyway
- ✅ Documentación Swagger UI

</td>
</tr>
</table>

---

## 🛠️ Tecnologías

<div align="center">

| 🔧 Tecnología | 📌 Versión | 💡 Uso |
|:---|:---:|:---|
| ☕ Java | `17` | Lenguaje principal |
| 🌱 Spring Boot | `4.0.3` | Framework base |
| 🔒 Spring Security | `4.0.3` | Autenticación y autorización |
| 🗃️ Spring Data JPA | `4.0.3` | Persistencia de datos |
| 🔑 Auth0 Java JWT | `4.4.0` | Tokens JWT |
| 🐬 MySQL | `8.0` | Base de datos relacional |
| 🪶 Flyway | `—` | Migraciones de base de datos |
| 🌶️ Lombok | `—` | Reducción de boilerplate |
| 📄 SpringDoc OpenAPI | `2.8.6` | Documentación Swagger UI |
| ✔️ Bean Validation | `—` | Validación de datos de entrada |

</div>

---

## 📁 Estructura del proyecto

```
📦 src/main/java/com/forohub/Foro_Hub/
│
├── 🎮 controller/
│   ├── AutenticacionController.java   ← POST /login
│   ├── TopicoController.java          ← CRUD /topicos
│   ├── RespuestaController.java       ← CRUD /respuestas
│   └── UsuarioController.java         ← CRUD /usuarios
│
├── 🧩 domain/
│   ├── topico/
│   │   ├── Topico.java
│   │   ├── TopicoRepository.java
│   │   ├── StatusTopico.java          ← Enum: NO_RESPONDIDO, SOLUCIONADO...
│   │   └── Datos*.java                ← DTOs de registro, actualización y listado
│   ├── respuesta/
│   │   ├── Respuesta.java
│   │   ├── RespuestaRepository.java
│   │   └── Datos*.java
│   ├── usuario/
│   │   ├── Usuario.java               ← Implementa UserDetails
│   │   ├── UsuarioRepository.java
│   │   └── Datos*.java
│   ├── curso/
│   ├── perfil/
│   └── ValidacionException.java
│
└── 🏗️ infra/
    ├── security/
    │   ├── SecurityConfigurations.java  ← Configuración de Spring Security
    │   ├── SecurityFilter.java          ← Filtro JWT por request
    │   ├── TokenService.java            ← Generación y validación de tokens
    │   ├── AutenticacionService.java    ← UserDetailsService
    │   └── DatosJWTToken.java
    ├── exceptions/
    │   └── TratadorDeErrores.java       ← Manejador global de excepciones
    └── springdoc/
        └── SpringDocConfiguration.java  ← Configuración de Swagger UI
```

---

## ⚙️ Requisitos previos

Asegúrate de tener instalado:

| 🔧 Herramienta | 📌 Versión mínima | 🔗 Descarga |
|:---|:---:|:---:|
| ☕ JDK | `17` | [Descargar](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) |
| 📦 Maven | `3.8+` | [Descargar](https://maven.apache.org/download.cgi) |
| 🐬 MySQL | `8.0+` | [Descargar](https://dev.mysql.com/downloads/mysql/) |

---

## 🚀 Configuración y ejecución

### `1` Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/foro-hub.git
cd foro-hub
```

### `2` Crear la base de datos

```sql
CREATE DATABASE foro_hub;
```

### `3` Configurar variables de entorno

| 🔑 Variable | 📝 Descripción | 🏷️ Valor por defecto |
|:---|:---|:---|
| `DATASOURCE_URL` | URL de conexión MySQL | `jdbc:mysql://localhost/foro_hub` |
| `DATASOURCE_USERNAME` | Usuario de MySQL | `root` |
| `DATASOURCE_PASSWORD` | Contraseña de MySQL | `root` |
| `JWT_SECRET` | Clave secreta para firmar tokens | `foro-hub-secret-key-2024` |

> [!WARNING]
> En producción, define siempre `JWT_SECRET` como variable de entorno con un valor largo, aleatorio y seguro.

### `4` Ejecutar el proyecto

```bash
./mvnw spring-boot:run
```

> Las migraciones de Flyway se ejecutan automáticamente. La API queda disponible en `http://localhost:8080` ✓

---

## 🔐 Autenticación

La API usa **JWT Bearer Token** con el siguiente flujo:

```
┌─────────────┐     POST /login          ┌─────────────┐
│   Cliente   │ ───────────────────────► │   API       │
│             │   { login, contrasena }  │             │
│             │ ◄─────────────────────── │             │
│             │   { jwTtoken: "eyJ..." } │             │
└─────────────┘                          └─────────────┘
       │
       │  Authorization: Bearer eyJ...
       ▼
┌─────────────┐     Cualquier endpoint   ┌─────────────┐
│   Cliente   │ ───────────────────────► │   API       │
│             │ ◄─────────────────────── │             │
│             │   Respuesta protegida    │             │
└─────────────┘                          └─────────────┘
```

> 🕐 Los tokens son válidos por **2 horas**.

---

## 📡 Endpoints

### 🔓 Públicos — sin autenticación

| Método | Endpoint | Descripción |
|:---:|:---|:---|
| ![POST](https://img.shields.io/badge/POST-49CC90?style=flat-square&logoColor=white) | `/login` | Autenticar y obtener token JWT |
| ![POST](https://img.shields.io/badge/POST-49CC90?style=flat-square&logoColor=white) | `/usuarios` | Registrar nuevo usuario |

---

### 💬 Tópicos — `/topicos`

> 🔒 Todos requieren `Authorization: Bearer <token>`

| Método | Endpoint | Descripción |
|:---:|:---|:---|
| ![GET](https://img.shields.io/badge/GET-61AFFE?style=flat-square&logoColor=white) | `/topicos` | Listar tópicos — filtra por `?curso=` y `?anio=` |
| ![GET](https://img.shields.io/badge/GET-61AFFE?style=flat-square&logoColor=white) | `/topicos/{id}` | Detalle de un tópico |
| ![POST](https://img.shields.io/badge/POST-49CC90?style=flat-square&logoColor=white) | `/topicos` | Crear nuevo tópico |
| ![PUT](https://img.shields.io/badge/PUT-FCA130?style=flat-square&logoColor=white) | `/topicos/{id}` | Actualizar tópico |
| ![DELETE](https://img.shields.io/badge/DELETE-F93E3E?style=flat-square&logoColor=white) | `/topicos/{id}` | Eliminar tópico |

---

### 💬 Respuestas — `/respuestas`

> 🔒 Todos requieren `Authorization: Bearer <token>`

| Método | Endpoint | Descripción |
|:---:|:---|:---|
| ![GET](https://img.shields.io/badge/GET-61AFFE?style=flat-square&logoColor=white) | `/respuestas` | Listar respuestas — filtra por `?topicoId=` |
| ![GET](https://img.shields.io/badge/GET-61AFFE?style=flat-square&logoColor=white) | `/respuestas/{id}` | Detalle de una respuesta |
| ![POST](https://img.shields.io/badge/POST-49CC90?style=flat-square&logoColor=white) | `/respuestas` | Crear nueva respuesta |
| ![PUT](https://img.shields.io/badge/PUT-FCA130?style=flat-square&logoColor=white) | `/respuestas/{id}` | Actualizar respuesta |
| ![DELETE](https://img.shields.io/badge/DELETE-F93E3E?style=flat-square&logoColor=white) | `/respuestas/{id}` | Eliminar respuesta |

---

### 👤 Usuarios — `/usuarios`

| Método | Endpoint | 🔒 Auth | Descripción |
|:---:|:---|:---:|:---|
| ![POST](https://img.shields.io/badge/POST-49CC90?style=flat-square&logoColor=white) | `/usuarios` | ❌ No | Registrar usuario |
| ![GET](https://img.shields.io/badge/GET-61AFFE?style=flat-square&logoColor=white) | `/usuarios` | ✅ Sí | Listar usuarios (paginado) |
| ![GET](https://img.shields.io/badge/GET-61AFFE?style=flat-square&logoColor=white) | `/usuarios/{id}` | ✅ Sí | Detalle de usuario |
| ![PUT](https://img.shields.io/badge/PUT-FCA130?style=flat-square&logoColor=white) | `/usuarios/{id}` | ✅ Sí | Actualizar nombre/correo |
| ![DELETE](https://img.shields.io/badge/DELETE-F93E3E?style=flat-square&logoColor=white) | `/usuarios/{id}` | ✅ Sí | Eliminar usuario |

---

## 🧪 Guía de uso con ejemplos

> Sigue estos pasos en orden usando **Postman**, **Insomnia**, **curl** o **Swagger UI**.

---

<details>
<summary><b>👤 Paso 1 — Registrar un usuario</b></summary>

<br/>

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

**✅ Response `201 Created`**
```json
{
  "id": 1,
  "nombre": "Carlos Ramírez",
  "correoElectronico": "carlos@forohub.com",
  "login": "carlosramirez"
}
```

> 🔒 La contraseña se almacena encriptada con BCrypt y nunca se devuelve en ningún response.

</details>

---

<details>
<summary><b>🔑 Paso 2 — Iniciar sesión y obtener el token JWT</b></summary>

<br/>

```http
POST http://localhost:8080/login
Content-Type: application/json

{
  "login": "carlosramirez",
  "contrasena": "Carlos2024!"
}
```

**✅ Response `200 OK`**
```json
{
  "jwTtoken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJBUEkgZm9yby5odWIiLCJzdWIiOiJjYXJsb3NyYW1pcmV6IiwiZXhwIjoxNzE2MDAwMDAwfQ.abc123..."
}
```

> 📋 Copia el valor de `jwTtoken`. Úsalo en todos los requests siguientes como:
> ```
> Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
> ```

</details>

---

<details>
<summary><b>🗄️ Paso 3 — Insertar datos de prueba en la base de datos</b></summary>

<br/>

Para crear tópicos necesitas al menos un **curso** en la base de datos. Ejecuta en MySQL:

```sql
-- Cursos de ejemplo
INSERT INTO cursos (nombre, categoria) VALUES
  ('Spring Boot 3',        'BACK_END'),
  ('Java y POO',           'BACK_END'),
  ('React con TypeScript', 'FRONT_END'),
  ('MySQL avanzado',       'BASE_DE_DATOS');

-- Perfil base
INSERT INTO perfiles (nombre) VALUES ('USER');
```

</details>

---

<details>
<summary><b>💬 Paso 4 — Crear un tópico</b></summary>

<br/>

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

**✅ Response `201 Created`**
```json
{
  "id": 1,
  "titulo": "¿Cómo configurar Spring Security con JWT?",
  "mensaje": "Hola, estoy intentando implementar autenticación con JWT en Spring Boot 3...",
  "fechaCreacion": "2024-11-15T10:30:00",
  "status": "NO_RESPONDIDO",
  "autorNombre": "Carlos Ramírez",
  "cursoNombre": "Spring Boot 3"
}
```

> ⚠️ Si se intenta crear un tópico con el mismo título y mensaje, la API devuelve `400 Bad Request`.

</details>

---

<details>
<summary><b>📋 Paso 5 — Listar tópicos con filtros</b></summary>

<br/>

**Todos los tópicos:**
```http
GET http://localhost:8080/topicos
Authorization: Bearer <tu_token>
```

**Filtrar por curso:**
```http
GET http://localhost:8080/topicos?curso=Spring Boot 3
Authorization: Bearer <tu_token>
```

**Filtrar por año:**
```http
GET http://localhost:8080/topicos?anio=2024
Authorization: Bearer <tu_token>
```

**Combinar filtros con paginación:**
```http
GET http://localhost:8080/topicos?curso=Java y POO&anio=2024&page=0&size=5
Authorization: Bearer <tu_token>
```

**✅ Response `200 OK`**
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

</details>

---

<details>
<summary><b>🔍 Paso 6 — Ver el detalle de un tópico</b></summary>

<br/>

```http
GET http://localhost:8080/topicos/1
Authorization: Bearer <tu_token>
```

**✅ Response `200 OK`**
```json
{
  "id": 1,
  "titulo": "¿Cómo configurar Spring Security con JWT?",
  "mensaje": "Hola, estoy intentando implementar autenticación con JWT en Spring Boot 3...",
  "fechaCreacion": "2024-11-15T10:30:00",
  "status": "NO_RESPONDIDO",
  "autorNombre": "Carlos Ramírez",
  "cursoNombre": "Spring Boot 3"
}
```

</details>

---

<details>
<summary><b>✍️ Paso 7 — Responder un tópico</b></summary>

<br/>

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

**✅ Response `201 Created`**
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

</details>

---

<details>
<summary><b>✅ Paso 8 — Marcar una respuesta como solución</b></summary>

<br/>

```http
PUT http://localhost:8080/respuestas/1
Authorization: Bearer <tu_token>
Content-Type: application/json

{
  "solucion": true
}
```

**✅ Response `200 OK`**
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

</details>

---

<details>
<summary><b>✏️ Paso 9 — Actualizar un tópico</b></summary>

<br/>

```http
PUT http://localhost:8080/topicos/1
Authorization: Bearer <tu_token>
Content-Type: application/json

{
  "titulo": "¿Cómo configurar Spring Security con JWT? [RESUELTO]",
  "mensaje": "Hola, estoy intentando implementar autenticación con JWT en Spring Boot 3...",
  "autorId": 1,
  "cursoId": 1
}
```

**✅ Response `200 OK`**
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

</details>

---

<details>
<summary><b>📋 Paso 10 — Listar respuestas de un tópico</b></summary>

<br/>

```http
GET http://localhost:8080/respuestas?topicoId=1
Authorization: Bearer <tu_token>
```

**✅ Response `200 OK`**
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

</details>

---

<details>
<summary><b>👤 Paso 11 — Actualizar perfil de usuario</b></summary>

<br/>

```http
PUT http://localhost:8080/usuarios/1
Authorization: Bearer <tu_token>
Content-Type: application/json

{
  "nombre": "Carlos Ramírez López",
  "correoElectronico": "carlos.nuevo@forohub.com"
}
```

**✅ Response `200 OK`**
```json
{
  "id": 1,
  "nombre": "Carlos Ramírez López",
  "correoElectronico": "carlos.nuevo@forohub.com",
  "login": "carlosramirez"
}
```

</details>

---

<details>
<summary><b>🗑️ Paso 12 — Eliminar recursos</b></summary>

<br/>

**Eliminar una respuesta:**
```http
DELETE http://localhost:8080/respuestas/1
Authorization: Bearer <tu_token>
```
**✅ Response `204 No Content`**

<br/>

**Eliminar un tópico:**
```http
DELETE http://localhost:8080/topicos/1
Authorization: Bearer <tu_token>
```
**✅ Response `204 No Content`**

</details>

---

### ⚠️ Respuestas de error comunes

| Código | Ícono | Situación | Ejemplo de respuesta |
|:---:|:---:|:---|:---|
| `400` | 🟡 | Campos obligatorios vacíos | `[{"campo": "titulo", "error": "must not be blank"}]` |
| `400` | 🟡 | Tópico duplicado | *(body vacío)* |
| `401` | 🔴 | Sin token o token inválido | *(body vacío)* |
| `403` | 🔴 | Token expirado | `"Token JWT invalido o expirado!"` |
| `404` | ⚫ | Recurso no encontrado | *(body vacío)* |

---

## 🗄️ Base de datos

El esquema se genera automáticamente mediante **Flyway** con 7 migraciones:

```
📂 db/migration/
 ├── V1 ──► perfiles
 ├── V2 ──► usuarios
 ├── V3 ──► usuarios_perfiles   (relación many-to-many)
 ├── V4 ──► cursos
 ├── V5 ──► topicos
 ├── V6 ──► respuestas
 └── V7 ──► login column → usuarios
```

**Diagrama de relaciones:**

```
    ┌──────────┐        ┌──────────────────┐        ┌──────────┐
    │ perfiles │◄───────│ usuarios_perfiles │────────►│ usuarios │
    └──────────┘        └──────────────────┘        └────┬─────┘
                                                         │ autor
                                              ┌──────────┴──────────┐
                                              │                     │
                                         ┌────▼─────┐        ┌─────▼──────┐
                                         │  topicos │        │ respuestas │
                                         └────┬─────┘        └────────────┘
                                              │ curso
                                         ┌────▼─────┐
                                         │  cursos  │
                                         └──────────┘
```

---

## 📚 Documentación interactiva

Con la aplicación en ejecución accede a **Swagger UI**:

```
🌐  http://localhost:8080/swagger-ui.html
```

<br/>

**Pasos para probar endpoints protegidos desde Swagger:**

```
1. 🔍  Abre Swagger UI en tu navegador
2. 📤  Ejecuta  POST /login  con tus credenciales
3. 📋  Copia el valor de  jwTtoken  del response
4. 🔓  Haz clic en el botón  Authorize 🔒  (esquina superior derecha)
5. 📝  Pega el token en el campo  Value  y confirma
6. ✅  Todos los endpoints quedan autorizados para la sesión
```

> 💡 SpringDoc agrega el prefijo `Bearer ` automáticamente — no lo escribas tú.

---

<br/>

<div align="center">

─────────────────────────────────────

**Foro Hub API** · Spring Boot 4 · Java 17

─────────────────────────────────────

</div>
