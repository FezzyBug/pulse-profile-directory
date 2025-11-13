# Pulse Profile Directory

Pulse Profile Directory is a Spring Boot microservice that resolves device configuration data for the Hookline Pulse demo fleet. The service exposes a tiny REST API and mirrors the `io.hookline.pulse.profile.service.ProfileDirectory` class referenced by LogTracer sample logs.

## Capabilities
- `/profiles/{deviceId}` returns a deterministic mock profile document
- Structured log statements for lookup, completion, and sync queueing events
- Optional in-memory cache via Spring Cache abstraction
- Ready for extension with real data sources or queue integrations

## Running Locally
```bash
sdk use java 17-tem       # ensure a JDK 17+
mvn spring-boot:run
```
The service listens on `http://localhost:8082`. Example request:
```bash
curl http://localhost:8082/profiles/buoy-0441
```

## Layout
```
src/main/java/io/hookline/pulse/profile/ProfileDirectoryApplication.java
src/main/java/io/hookline/pulse/profile/service/ProfileDirectory.java
src/main/java/io/hookline/pulse/profile/model/DeviceProfile.java
```

Use this repo as a starting point when publishing the Profile Directory microservice to GitHub.
