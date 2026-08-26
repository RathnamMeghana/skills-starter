---
inclusion: always
---
# Engineering Standards — Error Handling, Logging & Input Validation

## Error Handling
- No empty catch/except blocks. Every exception must be logged or re-thrown.
- Catch specific exception types; never catch generic Exception/Throwable unless re-throwing.
- Include context in error messages: what operation failed and what input triggered it.
- Return appropriate HTTP status codes (400 for bad input, 500 for server errors); never expose stack traces to clients.

## Logging
- Log at service boundaries (controller entry, external calls, error paths) with structured context (request ID, operation name).
- NEVER log secrets, tokens, passwords, or PII — reference them by key name only.
- Use correct log levels: ERROR for failures requiring action, WARN for recoverable issues, INFO for business events, DEBUG for diagnostics.
- Prefer structured logging (key-value or JSON) over free-form string concatenation.

## Input Validation
- Validate ALL external input at the edge (controllers, route handlers, CLI args) before it reaches business logic.
- Use framework validation annotations/decorators where available (@Valid, @NotNull, @Size, Pydantic models, etc.).
- Constrain type, length, range, and format explicitly; reject anything unexpected early.
- Return clear validation error messages to callers without leaking internal details.

> When generating or reviewing code, flag any violation of these rules explicitly, cite the specific rule, and propose a fix.
