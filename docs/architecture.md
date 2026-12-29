# Architecture

## Overview

A multi-module Maven project built on Java 25 and Spring Boot. The root project is the parent of two Spring Boot applications:

- `service` — a REST service, exposing web endpoints via Spring MVC, with Actuator enabled for operational endpoints (port 8080).
- `client` — a non-web application that calls the endpoints of `service` via Spring's `RestClient`.

## Current state

Both modules contain only their entry point — this section will grow as features are added.

## Future topics

- How features are organized and how `client` communicates with `service`.
- External dependencies and integrations.
- Configuration and profiles.
