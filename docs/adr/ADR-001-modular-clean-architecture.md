# ADR-001: Keep the domain independent

- **Status:** Accepted
- **Decision:** Split the solution into `order-domain`, `order-application`, and `order-adapters`.
- **Reason:** Business rules should be testable without Spring, JPA, HTTP, or a database. Application use cases depend on ports; adapters implement those ports.
- **Consequences:** Slightly more project structure, but domain tests run quickly and infrastructure can be replaced without rewriting business rules.
