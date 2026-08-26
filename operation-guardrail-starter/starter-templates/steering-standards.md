---
inclusion: always          # always | fileMatch | manual
# fileMatchPattern: '**/*.py'   # (only used with inclusion: fileMatch)
---
# <Team Name> Engineering Standards

## Security
- No secrets in source, logs, or images; load them from env / secret manager.
- Parameterise every query; reject string-built SQL.

## Errors & Logging
- No empty catch blocks. Log at boundaries with context; never log secrets or PII.

## Validation
- Validate and constrain all external input before business logic runs.

## Testing
- New public behaviour ships with a test. Bugfixes ship a regression test.

## Delivery
- Pin image versions; run as non-root; set K8s resource limits and probes.

> When generating or reviewing code, call out any violation and propose a fix.
