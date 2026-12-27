# Development Books

[![CI](https://github.com/2026-DEV3-013/DevelopmentBooks/actions/workflows/ci.yml/badge.svg)](https://github.com/2026-DEV3-013/DevelopmentBooks/actions/workflows/ci.yml)

A REST API that prices a basket of books, with discounts on sets of different titles, following the [Development Books kata](https://stephane-genicot.github.io/DevelopmentBooks.html).

Built with Java 25, Spring Boot 4, JUnit, AssertJ and springdoc-openapi.

## Requirements

- Java 25
- Nothing else: the Maven wrapper (`mvnw`) is included.

## Run

```bash
git clone https://github.com/2026-DEV3-013/DevelopmentBooks.git
cd DevelopmentBooks

./mvnw spring-boot:run       # Linux / macOS
.\mvnw.cmd spring-boot:run   # Windows
```

The API listens on `http://localhost:8080`.

## Test

```bash
./mvnw verify                # Windows: .\mvnw.cmd verify
```

This runs the unit and API tests and writes the coverage report to `target/site/jacoco/index.html`. The CI publishes the same report as the `coverage-report` artifact of each run.

## Use the API

`POST /api/v1/baskets/price` with the number of copies of each title:

```bash
curl -X POST http://localhost:8080/api/v1/baskets/price \
  -H "Content-Type: application/json" \
  -d '{"books": {"CLEAN_CODE": 2, "THE_CLEAN_CODER": 2, "CLEAN_ARCHITECTURE": 2, "TEST_DRIVEN_DEVELOPMENT_BY_EXAMPLE": 1, "WORKING_EFFECTIVELY_WITH_LEGACY_CODE": 1}}'
```

```json
{"total":320}
```

This `curl` command works on Linux, macOS and Git Bash. On Windows, use Swagger UI or Postman (see below).

| Key | Book |
| --- | --- |
| `CLEAN_CODE` | Clean Code |
| `THE_CLEAN_CODER` | The Clean Coder |
| `CLEAN_ARCHITECTURE` | Clean Architecture |
| `TEST_DRIVEN_DEVELOPMENT_BY_EXAMPLE` | Test Driven Development by Example |
| `WORKING_EFFECTIVELY_WITH_LEGACY_CODE` | Working Effectively with Legacy Code |

An invalid request returns `400` with a JSON body that explains the error:

```json
{"detail":"CLEAN_CODE must have between 1 and 1000 copies, got 0","status":400,"title":"Invalid basket"}
```

- `Invalid basket`: a quantity outside 1 to 1000, a missing quantity (`null`), or no `books` field.
- `Malformed request`: an unknown title, a decimal quantity, a title listed twice, or invalid JSON.

Other ways to call it:

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`. "Try it out" pre-fills generic keys; replace the body with the example above.
- **Postman**: import [`docs/DevelopmentBooks.postman_collection.json`](docs/DevelopmentBooks.postman_collection.json). Each request checks its expected response.

## Assumptions

- An empty basket costs 0.
- Each listed title has between 1 and 1000 copies. 1000 is a safety limit, far above a real order.
- Quantities are whole numbers, and a title listed twice is rejected rather than silently overwritten.
- Totals are exact decimal amounts in EUR (for example `187.5`). Display formatting is left to the client.

## Project structure

```
src/main/java/com/kata/developmentbooks/
├── DevelopmentBooksApplication
├── domain/   Book, Basket, Discount, SetGrouping, PriceCalculator, InvalidBasketException
└── api/      BasketPricingController, PriceRequest, PriceResponse, ApiExceptionHandler,
              DomainConfiguration, JsonConfiguration
```

## Design choices

- Two packages. `domain` is plain Java with no Spring dependency; `api` maps HTTP requests to the domain and domain errors to `400` responses.
- `Basket` validates itself when it is created, so the rest of the domain only sees valid baskets.
- `SetGrouping` builds the largest sets of different titles first, then replaces each pair of a 5-title set and a 3-title set by two 4-title sets (320 EUR instead of 322.5 EUR). With these discounts, it is the only swap that lowers the price.
- `Discount` is an enum holding the discount of each set size; `PriceCalculator` adds up the price of each set.
- Prices use `BigDecimal`, so amounts are exact.

## How it was built

Built test-first: a failing test is committed, then the code that makes it pass. Refactorings have their own commits. Each feature was built on its own branch and merged through a pull request once the CI passed. `git log --graph --oneline` shows the steps.

## Test coverage

In the JaCoCo report, the `domain` package has 98% instruction coverage and 95% branch coverage.
