# Game EXP Service

RESTful Spring Boot service for managing character experience and levels.
Designed as an in-memory, concurrency-safe system.

---

## Features

- In-memory character storage
- Atomic updates per character
- Multiple level-ups per request
- EXP accumulation at max level
- Fail-fast level configuration
- Validation & structured error responses
- Integration & concurrency tests

---

## Tech Stack

- Java 17
- Spring Boot 3
- ConcurrentHashMap + AtomicReference
- JUnit 5
- MockMvc
- Maven

---

## API

### Add Experience

`POST /api/v1/characters/{id}/exp`

Request:
```json
{ "exp": 150 }
```

Response:
```json
{
    "level": 2,
    "exp": 50
} 
```


## Get Character State

### GET /api/v1/characters/{id}

Response:
```json
{
    "level": 2,
    "exp": 50
}
```


## Configuration

### Configured via application.yml:

```json
level-up:
    levels:
        1: 100
        10: 110
        20: 120
        30: 150
        ...
```

- Configuration is validated on startup

- Application fails fast on invalid config



## Concurrency Model

- One AtomicReference per character

- Lock-free updates via updateAndGet

- No global locks

- Fully atomic per-character operations


## Tests

- Unit tests for domain logic

- Deterministic concurrency tests

- Integration tests with MockMvc

- Separate application-test.yml


## Running
```bash
mvn clean test
mvn spring-boot:run
```

## Design Principles

- Immutability

- Fail-fast configuration

- Explicit error handling

- Thread safety without locks