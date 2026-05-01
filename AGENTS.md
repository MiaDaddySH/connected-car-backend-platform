# AGENTS.md

## Project Purpose

Connected Car Backend Platform is a Java Spring Boot backend demo project.

Goals:
1. Build a realistic backend portfolio project.
2. Strengthen practical Java backend engineering skills.

## Architecture

Use a modular monolith architecture.

Use package-by-feature as the primary structure (not package-by-layer):
- `vehicle`
- `device`
- `telemetry`
- `command`
- `alert`
- `fleet`
- `common` (shared technical components only)

## Java / Spring Boot Coding Rules

- Keep code simple, explicit, and readable.
- Keep business logic in services, not controllers.
- Use DTOs for API request/response contracts.
- Do not expose JPA entities directly from controllers.
- Use validation annotations on request DTOs.
- Keep cross-feature shared setup in `common/config`.
- Keep cross-feature shared error handling in `common/exception`.
- Manage schema changes with Flyway migrations.

## Testing Expectations

- Add tests for important business logic and behavioral rules.
- Prefer unit tests for service logic and focused integration tests where needed.
- Keep tests reliable and runnable with Maven Wrapper (`./mvnw test`).

## Learning Requirement

After each implementation task, explain:
1. What was implemented.
2. Why it was designed that way.
3. Which Java / Spring Boot / SQL concepts are involved.
4. How to test it.
5. What can be improved later.

## Done Definition

A task is complete only when:
- The project builds.
- Relevant tests pass.
- The modular package-by-feature structure is respected.
- Documentation (README and related docs) is updated when needed.
