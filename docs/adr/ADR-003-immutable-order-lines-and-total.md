# ADR-003: Immutable order lines and derived total

- **Status:** Accepted
- **Decision:** Represent each line as an immutable record containing product ID, positive integer quantity, and unit price. Calculate total on demand.
- **Reason:** The brief requires immutable line prices and a total derived from prices and quantities.
- **Consequences:** Later product-price changes cannot alter an existing order line. `BigDecimal` avoids binary floating-point money calculations. Currency and rounding rules remain unspecified by the brief.
