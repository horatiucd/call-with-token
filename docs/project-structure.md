# Project Structure

## Layout

```
pom.xml                                         Parent POM: shared plugins and properties
<module>/pom.xml                                Module POM: module dependencies
<module>/src/main/java/com/hcd/callwithtoken/<module>/ Application code, organized by feature (see docs/coding-style.md)
<module>/src/main/resources/                    Configuration (application.properties, etc.)
<module>/src/test/java/com/hcd/callwithtoken/<module>/ Tests, mirroring the main package structure
docs/                                           Project documentation
```

`<module>` is either `client` or `service`.

## Current state

Only the application entry points (`ClientApplication`, `ServiceApplication`) exist so far. As features are added, each should live in its own package under the module's base package, containing whatever it needs (controller, service, model, etc.) rather than being split across shared `controller`/`service`/`repository` packages.
