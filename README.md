# Connected Car Backend Platform

Connected Car Backend Platform is a Spring Boot backend demo project following a modular monolith architecture.

## Current Status (Foundation Phase)

- Spring Boot application can start locally.
- PostgreSQL runs through Docker Compose.
- Application connects to PostgreSQL.
- Flyway is enabled for schema migration management.
- Business modules are planned but not implemented yet.

## Planned Feature Modules

- `vehicle`
- `device`
- `telemetry`
- `command`
- `alert`
- `fleet`

## Shared/Common Packages

- `common/config`
- `common/exception`

## Tech Stack

- Java 21
- Spring Boot 3
- Maven
- PostgreSQL
- Flyway
- JUnit 5

## Run and Test

1. Start PostgreSQL with Docker Compose.
2. Run tests:

```bash
./mvnw test
```

3. Start the application:

```bash
./mvnw spring-boot:run
```
