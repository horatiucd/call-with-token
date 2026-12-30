# Architecture

## Overview

A multi-module Maven project built on Java 25 and Spring Boot. The root project is the parent of two Spring Boot applications:

- `service` — a REST service, exposing web endpoints via Spring MVC, with Actuator enabled for operational endpoints (port 8080).
- `client` — a non-web application that calls the endpoints of `service` via Spring's `RestClient`.

## Security

Configured with Spring Security in `service`:

- `POST /oauth2/token` (Spring Authorization Server) issues a JWT to a client authenticating with its id and secret (HTTP Basic, `client_credentials` grant).
- Every other endpoint requires that JWT as a Bearer token, except `/actuator/health`.
- The signing key is generated at startup, so tokens do not survive a `service` restart and are not shared between instances.

`client` uses an `OAuth2ClientHttpRequestInterceptor` on its `RestClient`, which obtains, reuses and renews the token and sends it with each request.

The client secret comes from the `SERVICE_CLIENT_SECRET` environment variable, in both applications.

