# AGENTS.md

## Project

This repository is a Java Spring Boot backend demo project called Connected Car Backend Platform.

The purpose is both:
1. Build a realistic backend portfolio project.
2. Help the owner learn and consolidate Java backend knowledge.

## Architecture

Use a modular monolith architecture.

Prefer package-by-feature:

- vehicle
- device
- telemetry
- command
- alert
- common

Do not use package-by-layer as the main structure.

## Tech Stack

- Java 21
- Spring Boot 3
- Maven
- Spring Web
- Spring Data JPA
- PostgreSQL
- Flyway
- JUnit 5
- Testcontainers
- Docker
- GitHub Actions

## Coding Rules

- Keep code simple and readable.
- Use DTOs for API requests and responses.
- Do not expose JPA entities directly from controllers.
- Put business logic in services, not controllers.
- Use validation annotations for request DTOs.
- Use Flyway for database schema changes.
- Add tests for important business logic.

## Learning Requirement

After each implementation, explain:

1. What was implemented.
2. Why it was designed this way.
3. Which Java / Spring Boot / SQL concepts are involved.
4. How to test it.
5. What can be improved later.

## Done Definition

A task is complete only when:

- The project builds.
- Relevant tests pass.
- The code follows the modular structure.
- The README or documentation is updated when needed.