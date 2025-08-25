# Spring Boot CRUD with Cucumber and Sybase (Test Profile)

This project is a simple **Spring Boot 3 (Java 17)** CRUD app with:

- **H2 database** for development/runtime.
- **Cucumber integration tests**.
- **Docker Compose** setup for **Sybase DB** in test profile, preloading data via `init.sql`.

---

## 🔧 Requirements
- Java 17+
- Gradle
- Docker + Docker Compose

---

## 🚀 Running the Application (Dev with H2)
```bash
./gradlew bootRun
```
App will start on `http://localhost:8080`.

Endpoints:
- `GET /api/persons` → list all persons
- `POST /api/persons` → create person
- `GET /api/persons/{id}` → get by id
- `PUT /api/persons/{id}` → update person
- `DELETE /api/persons/{id}` → delete person

---

## 🧪 Running Integration Tests with Sybase

1. Start Sybase using docker compose:
```bash
docker-compose up -d
```

2. Run tests:
```bash
./gradlew test -Dspring.profiles.active=test
```

The `init.sql` script is mounted inside the container and preloads the `person` table with:
- Alice
- Bob

Cucumber test (`person.feature`) checks if these two records exist.

---

## 📂 Project Structure
```
springboot-crud-cucumber
 ├── build.gradle
 ├── docker-compose.yml
 ├── init.sql
 ├── src
 │   ├── main
 │   │   ├── java/com/example/demo/controller/PersonController.java
 │   │   ├── java/com/example/demo/model/Person.java
 │   │   ├── java/com/example/demo/repo/PersonRepository.java
 │   │   └── resources/application.yml
 │   └── test
 │       ├── java/com/example/demo/CucumberTest.java
 │       ├── java/com/example/demo/steps/PersonSteps.java
 │       └── resources/features/person.feature
```

---

## 📝 Notes
- Default **dev profile** → H2 (in-memory).
- **test profile** → Sybase (via docker-compose).
- JDBC driver used: **jTDS** (`net.sourceforge.jtds:jtds:1.3.1`).

---

Enjoy coding 🎉
