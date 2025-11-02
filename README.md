# University Enrollment System — Clean Architecture

A modular **University Enrollment System** built with **Clean Architecture**, exposing REST APIs for managing faculties, careers, courses, students, and course assignments. Includes Swagger documentation and full Docker support.

---

## Features

* Domain-driven Clean Architecture
* REST API (Spring Boot)
* Swagger / OpenAPI 3 documentation
* PostgreSQL persistence
* Docker & Docker Compose ready
* CRUD for:

    * Faculty
    * Career
    * Course
    * Student
* Course assignment / unassignment

---

## Technology Stack

| Layer            | Technology              |
| ---------------- | ----------------------- |
| Language         | Java 17                 |
| Framework        | Spring Boot             |
| Architecture     | Clean Architecture      |
| Database         | PostgreSQL 17           |
| ORM              | JPA / Hibernate         |
| Build tool       | Maven                   |
| Containerization | Docker & Docker Compose |
| API Docs         | Swagger / OpenAPI 3     |

---

## Run with Docker

### Build & start services (app + database)

```bash
docker compose up --build
```

### View logs

```bash
docker compose logs -f app
```

### Stop containers

```bash
docker compose down
```

### Stop and remove database data (optional)

```bash
docker compose down -v
```

---

## API Documentation

### Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

### OpenAPI JSON

```
http://localhost:8080/v3/api-docs
```

---

## Database Configuration

### Docker environment defaults

| Key                  | Value      |
| -------------------- | ---------- |
| DB name              | `uni_db`   |
| User                 | `postgres` |
| Password             | `postgres` |
| Host (inside Docker) | `db:5432`  |

### Local development example (`application.properties`)

```
server.port=8080
spring.jpa.hibernate.ddl-auto=create-drop
spring.datasource.url=jdbc:postgresql://localhost:5432/uni_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

---

## API Endpoints (Examples)

| Area       | Endpoints                                                                      |
| ---------- | ------------------------------------------------------------------------------ |
| Faculty    | `GET /api/v1/faculty`, `POST /api/v1/faculty`, `PUT /api/v1/faculty/{id}`      |
| Student    | `GET /api/v1/student`, `POST /api/v1/student`                                  |
| Course     | `GET /api/v1/course`, `POST /api/v1/course`                                    |
| Career     | `GET /api/v1/career`, `POST /api/v1/career`                                    |
| Assignment | `POST /api/v1/student-course/assign`, `DELETE /api/v1/student-course/unassign` |

---

## Requirements (if running without Docker)

* Java 17
* Maven
* Local PostgreSQL

---

## Troubleshooting

| Problem                                 | Solution                                           |
| --------------------------------------- | -------------------------------------------------- |
| Postgres already running on port `5432` | Remove port mapping in compose or use `5433:5432`  |
| Restart clean build                     | `docker compose build --pull && docker compose up` |
| Reset database volume                   | `docker compose down -v`                           |

---

This project demonstrates a practical real-world implementation of **Clean Architecture** for an academic enrollment domain.
