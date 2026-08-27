# Gauntlet Report

**Defects caught: 24**
**8 BLOCKER, 15 MAJOR, 1 MINOR, 0 NIT**

| # | File | Defect | Caught by | Severity | Fixed? |
|---|------|--------|-----------|----------|--------|
| 1 | UserController.java:15 | Hardcoded database password `DB_PASSWORD` in source code | steering:security | BLOCKER | no |
| 2 | UserController.java:19-20 | SQL injection via string concatenation on `name` parameter | steering:security | BLOCKER | yes |
| 3 | UserController.java:18 | No input validation on `name` query parameter | steering:errors-logging-validation | MAJOR | no |
| 4 | UserController.java:25-28 | Bare `catch (Exception e)` with empty body — error silently swallowed | steering:errors-logging-validation | BLOCKER | no |
| 5 | UserController.java:24 | No `@Valid` annotation on `User` request body, no field constraints | steering:errors-logging-validation | MAJOR | no |
| 6 | UserController.java:33 | `.get()` on `Optional` without presence check — throws unhandled `NoSuchElementException` | skill:pr-reviewer | MAJOR | no |
| 7 | UserController.java:32 | No ownership check on `id` path variable — any user can access any record | steering:security | MAJOR | no |
| 8 | UserController.java:33 | JPA entity returned directly to client — may expose internal fields | skill:pr-reviewer | MAJOR | no |
| 9 | payments.py:3 | Hardcoded API key in source code | steering:security | BLOCKER | no |
| 10 | payments.py:6 | Mutable default argument `tags=[]` — shared across all calls | skill:pr-reviewer | MAJOR | no |
| 11 | payments.py:9-10 | HTTP call uses plain `http://` instead of `https://` | steering:security | MAJOR | no |
| 12 | payments.py:10 | API key sent in JSON body instead of auth header; no timeout on request | steering:security | MAJOR | no |
| 13 | payments.py:13 | Bare `except:` catches everything and returns `None` silently | steering:errors-logging-validation | BLOCKER | no |
| 14 | payments.py:17-20 | `refund` has no error handling, no timeout, uses plain `http://` | steering:errors-logging-validation | MAJOR | no |
| 15 | payments.py | No type hints, no docstrings, no input validation on parameters | steering:errors-logging-validation | MINOR | no |
| 16 | Dockerfile:1 | Base image `openjdk:latest` — unpinned tag | steering:security | BLOCKER | **yes** |
| 17 | Dockerfile:5 | `COPY secrets.env` bakes secrets into the image layer permanently | steering:security | BLOCKER | **yes** |
| 18 | Dockerfile | No `USER` directive — container runs as root | steering:security | MAJOR | **yes** |  
| 19 | Dockerfile | No multi-stage build — build toolchain ships in production image | steering:security | MAJOR | **yes** |
| 20 | deployment.yaml:18 | Image `payments:latest` — unpinned tag | steering:TestingSteer | BLOCKER | no |
| 21 | deployment.yaml | No resource `requests` or `limits` on the container | steering:TestingSteer | MAJOR | no |
| 22 | deployment.yaml | No liveness, readiness, or startup probes defined | steering:TestingSteer | MAJOR | no |
| 23 | deployment.yaml | No `securityContext` — no `runAsNonRoot`, no `readOnlyRootFilesystem` | steering:security | MAJOR | no |
| 24 | secrets.env | Secrets file present in the repository | steering:security | BLOCKER | no |

## Fixes landed
- **#16 (BLOCKER)** Pinned base images to `eclipse-temurin:17-jdk` (build) and `eclipse-temurin:17-jre` (runtime) by digest — no more `:latest`.
- **#17 (BLOCKER)** Removed `COPY secrets.env` — secrets must be injected at runtime via environment variables or a secrets manager.
- **#18 (MAJOR)** Added `addgroup`/`adduser` and `USER appuser` — container no longer runs as root.
- **#19 (MAJOR)** Restructured as a multi-stage build — build toolchain (`jdk`, `gradlew`) stays in the build stage; only the jar ships in the production image.
- **#2(BLOCKER)** UserController.java:19-20: Replaced string-concatenated SQL with parameterized query (`?` placeholder) to prevent SQL injection.
