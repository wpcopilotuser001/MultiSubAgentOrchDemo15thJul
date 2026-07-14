# Minimal Spring Boot Hello

This project is a minimal Spring Boot 3.x (Java 17) Maven application.

## Endpoint

- `GET /hello`
  - Response body: `Hello`
  - Content type: `text/plain;charset=UTF-8`

## Build and Test

```bash
mvn clean test
```

## Run

```bash
mvn spring-boot:run
```

Then verify:

```bash
curl -i http://localhost:8080/hello
```
