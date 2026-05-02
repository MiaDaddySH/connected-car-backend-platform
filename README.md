# Connected Car Backend Platform

Connected Car Backend Platform is a Spring Boot backend demo project following a modular monolith architecture.

## Current Status (Vehicle Module v1)

- Spring Boot application can start locally.
- PostgreSQL runs through Docker Compose.
- Application connects to PostgreSQL.
- Flyway is enabled for schema migration management.
- Vehicle module v1 is implemented (create/get/list API + Flyway migration).
- Other business modules are planned and not implemented yet.

## Planned Feature Modules

- `device`
- `telemetry`
- `command`
- `alert`
- `fleet`

## Vehicle API (v1)

- `POST /api/v1/vehicles`
- `GET /api/v1/vehicles/{id}`
- `GET /api/v1/vehicles`

## Vehicle API Examples

### 1. Create Vehicle

Request:

```json
{
  "vin": "WP0ZZZA99ZS392124",
  "plateNumber": "AB1234",
  "manufacturer": "Porsche",
  "model": "911"
}
```

Success Response (`201 Created`):

```json
{
  "id": "44444444-4444-4444-4444-444444444444",
  "vin": "WP0ZZZA99ZS392124",
  "plateNumber": "AB1234",
  "manufacturer": "Porsche",
  "model": "911",
  "status": "ACTIVE",
  "createdAt": "2026-01-01T10:00:00Z",
  "updatedAt": "2026-01-01T10:00:00Z"
}
```

Validation Error Example (`400 Bad Request`):

```json
{
  "timestamp": "2026-05-02T11:00:00+02:00",
  "status": 400,
  "error": "Bad Request",
  "message": "vin must be exactly 17 characters",
  "path": "/api/v1/vehicles"
}
```

Duplicate VIN Example (`409 Conflict`):

```json
{
  "timestamp": "2026-05-02T11:00:00+02:00",
  "status": 409,
  "error": "Conflict",
  "message": "Vehicle vin already exists: WP0ZZZA99ZS392124",
  "path": "/api/v1/vehicles"
}
```

### 2. Get Vehicle By Id

`GET /api/v1/vehicles/{id}`

Success Response (`200 OK`):

```json
{
  "id": "44444444-4444-4444-4444-444444444444",
  "vin": "WP0ZZZA99ZS392124",
  "plateNumber": "AB1234",
  "manufacturer": "Porsche",
  "model": "911",
  "status": "ACTIVE",
  "createdAt": "2026-01-01T10:00:00Z",
  "updatedAt": "2026-01-01T10:00:00Z"
}
```

Not Found Example (`404 Not Found`):

```json
{
  "timestamp": "2026-05-02T11:00:00+02:00",
  "status": 404,
  "error": "Not Found",
  "message": "Vehicle not found: 55555555-5555-5555-5555-555555555555",
  "path": "/api/v1/vehicles/55555555-5555-5555-5555-555555555555"
}
```

### 3. List Vehicles

`GET /api/v1/vehicles`

Success Response (`200 OK`):

```json
[
  {
    "id": "44444444-4444-4444-4444-444444444444",
    "vin": "WP0ZZZA99ZS392124",
    "plateNumber": "AB1234",
    "manufacturer": "Porsche",
    "model": "911",
    "status": "ACTIVE",
    "createdAt": "2026-01-01T10:00:00Z",
    "updatedAt": "2026-01-01T10:00:00Z"
  }
]
```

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
