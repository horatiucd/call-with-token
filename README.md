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

Both applications require the `SERVICE_CLIENT_SECRET` environment variable, set to the same value. Start `service` first; `client` calls it twice, reusing the token for the second call and exits.

```
./mvnw -pl service spring-boot:run
./mvnw -pl client spring-boot:run
```

`service` logs each request it receives (`Securing POST /oauth2/token`, `Securing GET /greeting`), which shows that the token is requested only once.

## Documentation

See [AGENTS.md](AGENTS.md) for architecture, project structure, and coding style docs.
