---
inclusion: always
---
# Engineering Standards

## Testing
- Every new public method requires a test (happy path + at least one edge/error case).
- Bugfixes require a regression test written first, confirmed failing, then fixed (red-green).
- Tests must be independent, stateless, and use descriptive names: `test_<method>_<scenario>_<expected>`.
- Unit tests for all public methods; integration tests for system boundaries (DB, HTTP, file I/O). No production data in unit tests.

## Delivery & Hygiene
- Pin base image versions (no `latest` tags); run containers as non-root with a read-only filesystem where possible.
- Set K8s resource requests/limits and configure liveness, readiness, and startup probes on all workloads.
- Never commit secrets; use environment variables or a secrets manager. Rotate credentials on exposure.
- Keep dependencies up to date; remove unused dependencies. Flag any new dependency addition in the PR.
