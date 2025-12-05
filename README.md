# Java Annotations PoC

This project is a proof-of-concept for creating custom annotations in Java and reading them using reflection.

## Requirements

- Java 17
- Maven

## Running the application

```bash
mvn spring-boot:run
```

## Endpoint

- `GET /values`: Returns a list of enum values, excluding those annotated with `@HideValue`.
