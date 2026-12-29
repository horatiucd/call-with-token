# call-with-token

A multi-module Spring Boot project consisting of a REST `service` (Spring MVC and Actuator, port 8080) and its `client`, a non-web application calling it via `RestClient`.

## Prerequisites

- Java 25
- Spring Boot 4.2.1

## Build

```
./mvnw clean install
```

## Run

```
./mvnw -pl service spring-boot:run
./mvnw -pl client spring-boot:run
```

## Documentation

See [AGENTS.md](AGENTS.md) for architecture, project structure, and coding style docs.
