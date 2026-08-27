# Gauntlet Report — Vault Review

Defects caught: 15

1. UserController.java:28 — `@Value("${DB_PASSWORD}")` injects secret into controller field (BLOCKER, steering:security)
2. UserController.java:34 — `log.info` logs user-supplied person name — PII in logs (BLOCKER, steering:errors-logging-validation)
3. UserController.java:46 — `log.error` logs user name and email — PII in logs (BLOCKER, steering:errors-logging-validation)
4. UserController.java:47 — `catch (Exception e)` catches generic Exception instead of `DataAccessException` (MAJOR, steering:errors-logging-validation)
5. UserController.java:48 — `throw new RuntimeException` may leak stack trace to client (MAJOR, steering:errors-logging-validation)
6. UserController.java — No tests for the three public endpoints (MAJOR, steering:TestingSteer)
7. payments.py — No tests for `charge()` or `refund()` (MAJOR, steering:TestingSteer)
8. payments.py:8 — `os.environ["PAYMENTS_API_KEY"]` at module level crashes import with unhelpful KeyError (MINOR, skill:pr-reviewer)
9. Dockerfile:4 — `COPY . /app` copies secrets.env into image layer (BLOCKER, steering:security)
10. secrets.env — Secrets file committed to version control (BLOCKER, steering:security)
11. deployment.yaml:14 — `image: payments:latest` unpinned tag (MAJOR, steering:TestingSteer)
12. deployment.yaml — No resource requests or limits (MAJOR, steering:TestingSteer)
13. deployment.yaml — No liveness, readiness, or startup probes (MAJOR, steering:TestingSteer)
14. deployment.yaml — No securityContext (MINOR, steering:security)
15. deployment.yaml — Single replica, no PodDisruptionBudget (MINOR, skill:pr-reviewer)

Fixes landed: 19

1. UserController.java: SQL injection fixed — uses parameterised query with `?` placeholder
2. UserController.java: `@NotBlank @Size(max=255)` validation added on `name` query parameter
3. UserController.java: `@Valid` added on `@RequestBody User` to trigger bean validation
4. UserController.java: `Optional` handled with `.filter().map().orElseGet()` instead of bare `.get()`
5. UserController.java: Ownership check added via `Principal` — users can only access their own record
6. UserController.java: Raw JPA entity replaced with `Map` DTO — only id, name, email exposed
7. payments.py: API key loaded from `os.environ["PAYMENTS_API_KEY"]` instead of hardcoded
8. payments.py: Mutable default `tags=[]` fixed to `tags: Optional[list] = None`
9. payments.py: Base URL defaults to HTTPS (`https://payments.internal`)
10. payments.py: API key sent in `Authorization: Bearer` header instead of request body
11. payments.py: `timeout=5` set on all HTTP requests
12. payments.py: Bare `except:` replaced with `except requests.RequestException`
13. payments.py: Error logging added with context (amount, currency, txn, error)
14. payments.py: Input validation added to `charge()` and `refund()`
15. payments.py: Type hints, return types, and docstrings added
16. Dockerfile: Base images pinned by digest instead of `:latest`
17. Dockerfile: Multi-stage build separates build toolchain from production image
18. Dockerfile: Non-root user `appuser` added with `USER` directive
19. Dockerfile: `COPY secrets.env` removed — secrets no longer baked into image
