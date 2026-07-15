# Minimal Spring Boot Hello

This project is a minimal Spring Boot 3.x (Java 17) Maven application.

## Endpoint

- `GET /hello`
  - Response body: `Hello`
  - Content type: `text/plain;charset=UTF-8`
- `GET /good-morning`
  - Response body: `Good Morning`
  - Content type: `text/plain;charset=UTF-8`
- `GET /good-bye`
  - Response body: `Good Bye`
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
curl -i http://localhost:8080/good-morning
curl -i http://localhost:8080/good-bye
```
