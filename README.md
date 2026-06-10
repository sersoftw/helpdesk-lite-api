# HelpDesk Lite API

API REST para la gestion de incidencias tecnicas en un entorno empresarial.

Este proyecto esta pensado para portfolio junior DAM, especialmente para candidaturas de Java Junior, Backend Junior, QA Tester Junior, soporte de aplicaciones, SQL y desarrollo de APIs.

---

## Tecnologias utilizadas

- Java 21
- Spring Boot 3.5.14
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- MySQL Connector opcional
- Swagger / OpenAPI con springdoc
- JUnit 5 y Mockito
- Maven

---

## Funcionalidades

- Crear tickets de incidencia.
- Listar todos los tickets.
- Buscar un ticket por ID.
- Filtrar tickets por estado.
- Actualizar el estado de una incidencia.
- Actualizar la prioridad.
- Asignar responsable.
- Eliminar tickets.
- Validacion de datos de entrada.
- Gestion centralizada de errores.
- Carga automatica de datos de prueba.
- Documentacion interactiva con Swagger.
- Pruebas unitarias del servicio principal.

---

## Modelo de datos

Entidad principal: `Ticket`

| Campo | Tipo | Descripcion |
|---|---|---|
| id | Long | Identificador unico |
| titulo | String | Resumen breve de la incidencia |
| descripcion | String | Detalle del problema |
| estado | Enum | ABIERTO, EN_PROCESO, RESUELTO |
| prioridad | Enum | BAJA, MEDIA, ALTA |
| responsable | String | Persona o equipo asignado |
| fechaCreacion | LocalDateTime | Fecha de creacion |
| fechaCierre | LocalDateTime | Fecha de cierre si se resuelve |

---

## Arquitectura por capas

```mermaid
flowchart LR
    Cliente[Cliente REST / Swagger / Postman] --> Controller[Controller]
    Controller --> Service[Service]
    Service --> Repository[Repository]
    Repository --> DB[(H2 / MySQL)]
```

---

## Endpoints principales

| Metodo | Endpoint | Descripcion |
|---|---|---|
| GET | `/api/tickets` | Lista todos los tickets |
| GET | `/api/tickets?estado=ABIERTO` | Filtra por estado |
| GET | `/api/tickets/{id}` | Busca un ticket concreto |
| POST | `/api/tickets` | Crea un nuevo ticket |
| PATCH | `/api/tickets/{id}/estado` | Cambia el estado |
| PATCH | `/api/tickets/{id}/prioridad` | Cambia la prioridad |
| PATCH | `/api/tickets/{id}/responsable` | Asigna responsable |
| DELETE | `/api/tickets/{id}` | Elimina un ticket |

---

## Como ejecutar el proyecto

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/helpdesk-lite-api.git
cd helpdesk-lite-api
```

### 2. Ejecutar con Maven

```bash
mvn spring-boot:run
```

### 3. Abrir Swagger

```text
http://localhost:8080/swagger-ui/index.html
```

Tambien funciona esta ruta:

```text
http://localhost:8080/swagger-ui.html
```

### 4. Abrir la consola H2

```text
http://localhost:8080/h2-console
```

Datos de conexion:

```text
JDBC URL: jdbc:h2:mem:helpdeskdb
Usuario: sa
Password: dejar vacio
```

---

## Ejemplo de creacion de ticket

```json
{
  "titulo": "Error en la pantalla de login",
  "descripcion": "El usuario introduce credenciales correctas pero recibe un error 500.",
  "prioridad": "ALTA",
  "responsable": "Soporte Nivel 1"
}
```

---

## Pruebas

Para ejecutar las pruebas:

```bash
mvn test
```

Pruebas incluidas:

- Crear ticket con estado inicial ABIERTO.
- Cambiar ticket a RESUELTO y asignar fecha de cierre.
- Comprobar excepcion cuando no existe un ticket.

---

## Capturas recomendadas para GitHub

Guarda las capturas dentro de:

```text
docs/screenshots/
```

Capturas recomendadas:

1. Proyecto abierto en Eclipse o IntelliJ.
2. Swagger UI mostrando los endpoints.
3. Peticion POST creando un ticket.
4. Peticion GET listando tickets.
5. Consola H2 mostrando la tabla `TICKETS`.

Ejemplo para insertar capturas en este README:

```md
![Swagger UI](docs/screenshots/swagger-ui.png)
![Crear ticket](docs/screenshots/post-ticket.png)
![Listado de tickets](docs/screenshots/get-tickets.png)
```

---

## Texto para incluir en el portfolio

**HelpDesk Lite API** es una API REST desarrollada con Java y Spring Boot para gestionar incidencias tecnicas en un entorno empresarial. El proyecto aplica arquitectura por capas, persistencia con JPA, validaciones, gestion centralizada de errores, documentacion Swagger y pruebas unitarias basicas.

---

## Texto para CV o InfoJobs

Desarrollo de una API REST en Java Spring Boot para gestion de incidencias IT, aplicando arquitectura por capas, persistencia con JPA, validaciones, documentacion Swagger y pruebas unitarias con JUnit y Mockito.

---

## Posibles mejoras futuras

- Autenticacion con Spring Security y JWT.
- Roles de usuario: administrador, tecnico y cliente.
- Frontend con Angular, React o Vue.
- Migracion definitiva a MySQL.
- Dockerizacion con Docker Compose.
- Integracion continua con GitHub Actions.
