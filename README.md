# LSP Payments (Java)

A tiny Java/Maven project that demonstrates **Liskov Substitution Principle (LSP)** using payment methods.

## Specification
- A `PaymentMethod` can process a **non‑negative** amount and returns a `Receipt`.
- Implementations: `CreditCardPayment`, `UpiPayment`, `CashPayment`.
- A `PaymentProcessor` accepts any `PaymentMethod` and processes a payment.
- **Contract:** `process(amount)` must accept all non‑negative amounts and fail for negatives with `IllegalArgumentException`. Subclasses must not strengthen preconditions or weaken postconditions.

## Architecture & Design
- `PaymentMethod` (interface) defines the capability.
- `AbstractPayment` enforces the contract with a final `process` method and a template method `doProcess` implemented by subclasses. This preserves LSP.
- `Receipt` is an immutable value object.
- `PaymentProcessor` depends on the abstraction only.

```
PaymentMethod
      ▲
      │
AbstractPayment ──▶ Receipt
  ▲     ▲    ▲
  │     │    │
Credit  Upi  Cash
```

## Implementation Notes
- Less than 100 LOC of product code.
- No I/O or external gateways; implementation just simulates processing.
- Clean, small classes and methods; Java 17.

## Testing
- JUnit 5 tests validate:
  - All concrete methods can be used through `PaymentMethod` without changing behavior (substitutability).
  - Negative amounts are rejected by all implementations (consistent preconditions).
  - Postconditions: returned `Receipt` reflects the amount and success.

## How to build & run tests
```bash
mvn -q -v            # verify Maven works
mvn clean compile    # compile code
mvn checkstyle:check # Checkstyle:check
mvn -q test          # run unit tests
```

## Coding Standards
- Simple Checkstyle config (`checkstyle.xml`) included (Google-style base with a few relaxed rules). Run with your IDE or maven-checkstyle-plugin if desired.

## Documentation
- This README serves as specification, architecture, design, implementation notes, and test plan.
