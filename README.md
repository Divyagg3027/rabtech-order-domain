# Order Domain Model — Rabtech Academy Internship Task

Java 17 Maven multi-module implementation of the supplied Order requirements.

## Modules
- `order-domain`: pure Java domain model. No Spring, JPA, HTTP, database, or third-party runtime dependencies.
- `order-application`: use-case orchestration and outbound ports for persistence, notifications, and time.
- `order-adapters`: in-memory test adapters.

## State model
- `DRAFT -> CONFIRMED` (requires at least one line)
- `DRAFT -> CANCELLED`
- `CONFIRMED -> PAID`
- `CONFIRMED -> CANCELLED`
- `PAID` and `CANCELLED` are terminal.

**Explicit assumption:** the brief does not list every allowed transition. This implementation allows cancellation from DRAFT or CONFIRMED, and treats PAID/CANCELLED as terminal. Confirm this assumption with your mentor if their expected workflow differs.

## Domain rules
- Quantity is an `int` and must be greater than zero.
- `OrderLine` is an immutable Java record; its unit price is captured when the line is created.
- Total is calculated from line unit prices × quantities; it is not separately stored.
- Money uses `BigDecimal`. This sample does not impose a currency or rounding policy because the brief does not specify one.

## Build and test
Install JDK 17+ and Maven, then run from this folder:

```bash
mvn clean test
```

## Architecture
The dependency direction is `order-adapters -> order-application -> order-domain`.
The domain module knows nothing about the application ports or adapters. The application layer depends on interfaces (ports), and adapters implement those interfaces.

## Suggested public repository contents
Commit this complete project, then submit the public GitHub repository URL in the internship portal. Do not make the repository public until you have removed any secrets or personal information.
