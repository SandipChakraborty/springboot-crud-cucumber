# Spring Boot CRUD Application with Cucumber & MySql (Test Profile)

A lightweight Spring Boot 3 (Java 17) application showcasing basic CRUD operations using a `Person` entity, with both in-memory and Dockerized MySql database setups and integrated Cucumber tests.

---

##  Features

- **CRUD REST API**: Create, Read, Update, Delete `Person` entities.
- **Live Development**: Uses MySql in-memory database for quick development feedback loops.
- **Integration Testing**: Employs Cucumber for BDD-style integration tests.
- **Test Profile**: Leverages Docker Compose to spin up MySql database for test validations.
- **Seed Data**: Preloads sample data (`Alice`, `Bob`) via `init.sql`.

---

##  Tech Stack & Requirements

- **Java JDK 17+**
- **Gradle** as build automation
- **Docker + Docker Compose**
- **Spring Boot 3**
- **MySql Database** (default development environment)
- **MySql via Docker** (test environment)
- **Cucumber JVM** for integration testing
- **jTDS JDBC Driver** (`net.sourceforge.jtds:jtds:1.3.1`)

---

##  Quickstart

### Running the App (Development Mode - MySql)
```bash
./gradlew bootRun
```
- Access the REST API at `http://localhost:8080`.
- Supported endpoints:
  - `GET /api/persons` — List all persons
  - `POST /api/persons` — Create a new person
  - `GET /api/persons/{id}` — Retrieve a person by ID
  - `PUT /api/persons/{id}` — Update existing person
  - `DELETE /api/persons/{id}` — Remove a person by ID

### Running Integration Tests (Test Mode - MySql)
1. Launch MySql container:
    ```bash
    docker-compose up -d
    ```
2. Execute tests:
    ```bash
    ./gradlew cucumber -Dspring.profiles.active=test
    ```
   The container auto-loads `init.sql` to prepopulate `person` table with sample data (`Alice`, `Bob`), which your Cucumber tests verify.

---

##  Project Structure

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

##  Notes & Tips

- **Profiles Management**:  
  - Default: `dev` profile → uses MySql DB via Docker Compose
  - `test` profile → connects to MySql via Docker Compose

- **Docker Compose**: Use `init.sql` to pre-seed data for synchronized test scenarios.

- **Cucumber Specs**: Located in `person.feature`, step definitions in `PersonSteps.java`, triggered via `CucumberTest.java`.

---

##  Future Enhancements

- Implement validation (e.g., via Spring Validation)
- Expand entities (e.g., `Address`, `Department`)
- Use Docker for the dev profile (extending beyond MySql)
- CI pipeline integration (GitHub Actions, Jenkins)

---

##  Contact & Contribution

For any questions or feedback, feel free to [open an issue](https://github.com/SandipChakraborty/springboot-crud-cucumber/issues) or reach out directly.

---
