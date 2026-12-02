# ADR-002: Order lifecycle

- **Status:** Accepted as an implementation assumption; validate with the task mentor.
- **Decision:** `DRAFT -> CONFIRMED`, `DRAFT -> CANCELLED`, `CONFIRMED -> PAID`, and `CONFIRMED -> CANCELLED`.
- **Reason:** The brief explicitly names the four states and forbids paying a cancelled order and returning a paid order to draft. A confirmation must also require at least one line.
- **Terminal states:** `PAID` and `CANCELLED`.
- **Open question:** The brief does not explicitly state whether a paid order may be cancelled. This implementation rejects that transition.
