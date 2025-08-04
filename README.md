# Petstore API Tests

Automated API test project for the **Swagger Petstore** `store` endpoints using **Java**, **Rest Assured**, **TestNG**, and **Allure**.

## Tech Stack

- Java 20
- Maven
- Rest Assured
- TestNG
- Allure Reports
- Lombok
- Log4j2

---

## Getting Started

### Prerequisites

- **Java 20+**
- **Maven**
- **Allure CLI**

## Installation

```bash
git clone https://github.com/your-username/petstore-api-tests.git
cd petstore-api-tests
mvn clean install
```

---

## Running Tests

Run all tests with:

```bash
mvn clean test
```

---

## Generating Allure Report

After test execution:

```bash
allure serve target/allure-results
```

> This will open a local HTML report in your browser.

---

## Project Structure

```
src
├── main
│   └── java
│       ├── clients          → API clients
│       ├── config           → Config reader
│       ├── filters          → Custom filters for logging
│       ├── models           → Request/response DTOs
│       └── specs            → Request/response specs
├── test
│   └── java
│       ├── tests            → Test classes
│       ├── base             → Base test logic (setup/teardown)
│       └── utils            → Reusable test helpers
resources
├── config.properties        → Base URL and configs
└── schemas                  → JSON schemas
```

---

## Test Approach

- The current checks are generally superficial and mostly focused on structural and technical correctness rather than business logic. Validation is done using both JSON schema assertions and checks for specific values. However, the most reliable approach is to parse the response and assert relevant fields explicitly - the choice depends on the actual test objective and target behavior.
- Each test uses clean setup/teardown via `BaseTest`.
- Request/Response spec is centralized for reusability.
- Schema validation with `json-schema-validator`.
- IDs for test data are generated randomly and tracked for cleanup.
- Logging via Log4j2 and custom Rest Assured filter.

---

## Endpoints Covered

- `GET /store/inventory`
- `POST /store/order`
- `GET /store/order/{orderId}`
- `DELETE /store/order/{orderId}`

---

