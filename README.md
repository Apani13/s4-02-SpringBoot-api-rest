# 🍊 S04.02 – Fruit API (H2 + Spring Boot)

## 🎯 Objective

This project consists of developing a simple **REST API** for managing fruit stock, built with **Spring Boot** and **H2 in-memory database**.

The goal is to understand how to:
- Create REST endpoints with Spring Boot.
- Implement full CRUD operations.
- Persist data using **Spring Data JPA**.
- Validate requests with annotations.
- Manage HTTP responses and status codes correctly.
- Test controllers with **MockMvc**.
- Package the app into a **Docker image** using a multi-stage build.

---

## ⚙️ Technologies

- Java 21
- Spring Boot 3.x
  - Spring Web
  - Spring Data JPA
  - Validation (Jakarta)
- H2 Database
- JUnit 5 + MockMvc
- Docker (multi-stage build)

---

## 🌐 Endpoints

| Method | Endpoint        | Description              | Responses |
|:-------|:----------------|:--------------------------|:-----------|
| `POST` | `/fruits`       | Create new fruit          | 201 / 400  |
| `GET`  | `/fruits`       | Get all fruits            | 200        |
| `GET`  | `/fruits/{id}`  | Get fruit by id           | 200 / 404  |
| `PUT`  | `/fruits/{id}`  | Update fruit by id        | 200 / 400 / 404 |
| `DELETE` | `/fruits/{id}` | Delete fruit by id        | 204 / 404  |

---

## 🧪 Tests

All CRUD endpoints are covered with integration tests using **MockMvc**.

To run tests:

```bash
mvn test
```

---

## 💾 H2 Database

By default, the app uses an **in-memory H2 database**.
You can open the console at:

`http://localhost:8080/h2-console`

**Settings:**
- JDBC URL → `jdbc:h2:mem:fruitdb`
- User → `sa`
- Password → *(leave empty)*

---

## 🐳 Docker

The app includes a **multi-stage Dockerfile**:

1. **Build stage:** uses Maven to compile and package the app.
2. **Runtime stage:** copies only the final JAR to a lightweight JRE image.

### Build the image
```bash
docker build -t fruit-api-h2:1.0.0 .
```

### Run the container
```bash
docker run --rm -p 8080:8080 --name fruit-api-h2 fruit-api-h2:1.0.0
```

### Test the API
```bash
curl -X GET http://localhost:8080/fruits
```
---
