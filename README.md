# Spring Boot MVC + Service + PostgreSQL Example

This project is a small Spring Boot example built with the MVC + Service pattern. It demonstrates the following five features:

1. Create
2. Update
3. Delete
4. Read
5. Login

This repository was created as a language-learning project and is a simple example written through vibe coding. It was generated to compare how different programming languages and architectures approach the same backend structure, using a basic Spring Boot example as a reference.

Passwords are stored using `BCrypt` hashing.

## Tech Stack

- Java 17
- Spring Boot 3.3.2
- Spring Web
- Spring Data JPA
- PostgreSQL
- Spring Security Crypto (BCrypt)

## Database Setup

Create a PostgreSQL database using the following SQL:

```sql
CREATE DATABASE spring_mvc_db;
```

The default connection information is configured in `src/main/resources/application.yml`.

- URL: `jdbc:postgresql://localhost:5432/spring_mvc_db`
- Username: `postgres`
- Password: `postgres`

You can modify these values to match your local environment.

## Run

```bash
mvn spring-boot:run
```

## API

Base URL: `http://localhost:8080`

### 1) Create User

`POST /api/users`

```json
{
  "username": "tester01",
  "password": "password123",
  "email": "tester01@example.com"
}
```

### 2) Update User

`PUT /api/users/{id}`

```json
{
  "username": "tester01_new",
  "email": "tester01_new@example.com"
}
```

### 3) Delete User

`DELETE /api/users/{id}`

### 4) Get User

`GET /api/users/{id}`

### 5) Login

`POST /api/auth/login`

```json
{
  "username": "tester01",
  "password": "password123"
}
```

During login, the submitted password is compared with the BCrypt hash stored in the database.

## Notes

This project is intended for learning and experimentation. It was intentionally created as a lightweight backend example to practice Spring MVC, service-layer design, database integration, and security basics in English.
