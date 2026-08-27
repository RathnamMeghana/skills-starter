# Gauntlet Report — The Vault Breakers

**Defects caught: 24**
**8 BLOCKER, 15 MAJOR, 1 MINOR, 0 NIT**

## UserController.java

| # | Line | Defect | Caught by | Severity | Fixed? |
|---|------|--------|-----------|----------|--------|
| 1 | 15 | Hardcoded database password `DB_PASSWORD` in source code | steering:security | BLOCKER | no |
| 2 | 19-20 | SQL injection via string concatenation on `name` parameter | steering:security | BLOCKER | yes |
| 3 | 18 | No input validation on `name` query parameter | steering:errors-logging-validation | MAJOR | no |
| 4 | 25-28 | Bare `catch (Exception e)` with empty body — error silently swallowed | steering:errors-logging-validation | BLOCKER | no |
| 5 | 24 | No `@Valid` annotation on `User` request body, no field constraints | steering:errors-logging-validation | MAJOR | no |
| 6 | 33 | `.get()` on `Optional` without presence check — throws unhandled `NoSuchElementException` | skill:pr-reviewer | MAJOR | no |
| 7 | 32 | No ownership check on `id` path variable — any user can access any record | steering:security | MAJOR | no |
| 8 | 33 | JPA entity returned directly to client — may expose internal fields | skill:pr-reviewer | MAJOR | no |

## payments.py

| # | Line | Defect | Caught by | Severity | Fixed? |
|---|------|--------|-----------|----------|--------|
| 9 | 3 | Hardcoded API key in source code | steering:security | BLOCKER | yes |
| 10 | 6 | Mutable default argument `tags=[]` — shared across all calls | skill:pr-reviewer | MAJOR | yes |
| 11 | 9-10 | HTTP call uses plain `http://` instead of `https://` | steering:security | MAJOR | yes |
| 12 | 10 | API key sent in JSON body instead of auth header; no timeout on request | steering:security | MAJOR | yes |
| 13 | 13 | Bare `except:` catches everything and returns `None` silently | steering:errors-logging-validation | BLOCKER | yes |
| 14 | 17-20 | `refund` has no error handling, no timeout, uses plain `http://` | steering:errors-logging-validation | MAJOR | yes |
| 15 | — | No type hints, no docstrings, no input validation on parameters | steering:errors-logging-validation | MINOR | yes |

## Dockerfile

| # | Line | Defect | Caught by | Severity | Fixed? |
|---|------|--------|-----------|----------|--------|
| 16 | 1 | Base image `openjdk:latest` — unpinned tag | steering:security | BLOCKER | yes |
| 17 | 5 | `COPY secrets.env` bakes secrets into the image layer permanently | steering:security | BLOCKER | yes |
| 18 | — | No `USER` directive — container runs as root | steering:security | MAJOR | yes |
| 19 | — | No multi-stage build — build toolchain ships in production image | steering:security | MAJOR | yes |

## deployment.yaml

| # | Line | Defect | Caught by | Severity | Fixed? |
|---|------|--------|-----------|----------|--------|
| 20 | 18 | Image `payments:latest` — unpinned tag | steering:TestingSteer | BLOCKER | no |
| 21 | — | No resource `requests` or `limits` on the container | steering:TestingSteer | MAJOR | no |
| 22 | — | No liveness, readiness, or startup probes defined | steering:TestingSteer | MAJOR | no |
| 23 | — | No `securityContext` — no `runAsNonRoot`, no `readOnlyRootFilesystem` | steering:security | MAJOR | no |

## secrets.env

| # | Line | Defect | Caught by | Severity | Fixed? |
|---|------|--------|-----------|----------|--------|
| 24 | — | Secrets file present in the repository | steering:security | BLOCKER | no |

## Fixes landed

- **#2 (BLOCKER)** UserController.java: Replaced string-concatenated SQL with parameterised query (`?` placeholder) to prevent SQL injection.
- **#9 (BLOCKER)** payments.py: API key loaded from `os.environ["PAYMENTS_API_KEY"]` instead of hardcoded.
- **#10 (MAJOR)** payments.py: Changed `tags=[]` to `tags=None` with `if tags is None: tags = []` inside function body.
- **#11 (MAJOR)** payments.py: All URLs changed to HTTPS via configurable `PAYMENTS_BASE_URL`.
- **#12 (MAJOR)** payments.py: API key moved to `Authorization: Bearer` header; `timeout=5` added to all requests.
- **#13 (BLOCKER)** payments.py: Bare `except:` replaced with `except requests.RequestException`; error logged with context and re-raised.
- **#14 (MAJOR)** payments.py: `refund` now has error handling, timeout, HTTPS, and input validation.
- **#15 (MINOR)** payments.py: Type hints, docstrings, and input validation added to both `charge` and `refund`.
- **#16 (BLOCKER)** Dockerfile: Pinned base images to `eclipse-temurin:17-jdk` (build) and `eclipse-temurin:17-jre` (runtime) by digest.
- **#17 (BLOCKER)** Dockerfile: Removed `COPY secrets.env` — secrets must be injected at runtime.
- **#18 (MAJOR)** Dockerfile: Added `addgroup`/`adduser` and `USER appuser` — container no longer runs as root.
- **#19 (MAJOR)** Dockerfile: Restructured as a multi-stage build — only the JAR ships in the production image.
