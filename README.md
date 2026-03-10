# Foro Hub API

API REST para la gestión de un foro académico construida con Spring Boot 3, Java 17, JPA, Flyway, PostgreSQL y autenticación JWT.

## Resumen

- gestión de tópicos
- persistencia relacional
- validaciones de negocio
- autenticación y autorización con JWT
- endpoints adicionales para usuarios y respuestas

## Stack

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- Spring Security
- Flyway
- PostgreSQL
- Maven
- JWT Auth0

## Funcionalidades

- CRUD completo de `topicos`
- CRUD de `usuarios`
- CRUD de `respuestas`
- validación de campos obligatorios
- prevención de tópicos duplicados por `titulo + mensaje`
- migraciones versionadas con Flyway
- autenticación con usuario y contraseña
- protección de rutas mediante bearer token

## Arquitectura

```text
src/main/java/com/forohub/api
|-- controller
|-- domain
|   |-- common
|   |-- curso
|   |-- respuesta
|   |-- topico
|   `-- usuario
`-- infra
    |-- exception
    `-- security
```

## Base de datos

Motor usado:

- PostgreSQL

Base esperada:

```sql
CREATE DATABASE forohub;
```

Flyway crea la estructura e inserta datos semilla al iniciar la aplicación.

## Ejecución

puerto: `8081`.

Comando para PowerShell:

```powershell
mvn "-Dspring-boot.run.arguments=--server.port=8081" spring-boot:run
```

Verificación rápida:

- `GET http://localhost:8081/`

## Usuario semilla

- email: `admin@forohub.com`
- password: `password`

## Autenticación

### Login

- Método: `POST`
- URL: `http://localhost:8081/login`
- Header: `Content-Type: application/json`

Body:

```json
{
  "email": "admin@forohub.com",
  "password": "password"
}
```

Respuesta esperada:

```json
{
  "token": "jwt-aqui",
  "type": "Bearer"
}
```

## Endpoints

### Públicos

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/` | Estado básico de la API |
| POST | `/login` | Autenticación y generación de JWT |

### Tópicos

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/topicos` | Crear tópico |
| GET | `/topicos` | Listar tópicos |
| GET | `/topicos/{id}` | Obtener detalle de un tópico |
| PUT | `/topicos/{id}` | Actualizar tópico |
| DELETE | `/topicos/{id}` | Eliminar tópico |

### Usuarios

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/usuarios` | Crear usuario |
| GET | `/usuarios` | Listar usuarios |
| GET | `/usuarios/{id}` | Obtener detalle de usuario |
| PUT | `/usuarios/{id}` | Actualizar usuario |
| DELETE | `/usuarios/{id}` | Eliminar usuario |

### Respuestas

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/respuestas` | Crear respuesta |
| GET | `/respuestas` | Listar respuestas |
| GET | `/respuestas/{id}` | Obtener detalle de respuesta |
| PUT | `/respuestas/{id}` | Actualizar respuesta |
| DELETE | `/respuestas/{id}` | Eliminar respuesta |

## Ejemplos de uso

### Listar tópicos

Ruta:

- `GET http://localhost:8081/topicos`

Header:

- `Authorization: Bearer <token>`

### Obtener detalle de un tópico

Ruta:

- `GET http://localhost:8081/topicos/1`

Header:

- `Authorization: Bearer <token>`

### Actualizar tópico

Ruta:

- `PUT http://localhost:8081/topicos/1`

Headers:

- `Content-Type: application/json`
- `Authorization: Bearer <token>`

### Eliminar tópico

Ruta:

- `DELETE http://localhost:8081/topicos/1`

Header:

- `Authorization: Bearer <token>`

## Validación realizada

- conexión real validada contra PostgreSQL local
- aplicación levantada correctamente en `http://localhost:8081`
- `POST /login` probado exitosamente en Postman
- emisión de JWT confirmada
