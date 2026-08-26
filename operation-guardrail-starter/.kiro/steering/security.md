---
inclusion: always
---
# Engineering Standards — Security & Secrets

## Secrets Management
- NEVER put secrets (passwords, API keys, tokens, connection strings) in source code, logs, or container images.
- Load all secrets from environment variables or a dedicated secret manager (e.g. K8s Secrets, AWS Secrets Manager) at runtime.
- NEVER commit `.env` files, `secrets.*` files, or any file containing credentials to version control.
- If a secret is detected in code, flag it as a BLOCKER and propose loading it from the environment instead.

## SQL & Injection Prevention
- ALWAYS use parameterised queries or prepared statements for database access.
- String-concatenated SQL is rejected unconditionally — no exceptions, no "just for dev".
- Apply the same rule to OS commands, LDAP queries, and any other interpreter input.

## Transport Security
- All external HTTP calls must use HTTPS. Plain `http://` endpoints are flagged as MAJOR unless targeting localhost in a test.
- Never pass secrets as URL query parameters — use headers or request bodies.

## Input at the Boundary
- Validate and constrain all external input (request params, path variables, request bodies) before it reaches business logic.
- Reject unexpected types, missing required fields, and values outside allowed ranges.
- Never trust client-supplied IDs without ownership checks.

## Container & Image Security
- Never COPY secret files into Docker images (they persist in image layers even if deleted later).
- Pin base images by version or digest — never use `:latest`.
- Run containers as a non-root user.
- Use multi-stage builds to exclude build toolchains from production images.

> When generating or reviewing code, flag any violation of these rules explicitly with its severity (BLOCKER/MAJOR/MINOR) and propose a concrete fix.
