---
name: pr-reviewer
description: >
  Reviews a code file or diff for security, error-handling, testing, validation,
  and delivery issues. Use when the user asks to review, audit, or check code
  quality of a file, change, or pull request.
---

# PR Reviewer

## When to use

When asked to review a file, diff, or set of changes for quality and defects before merge.

## Severity definitions

- **BLOCKER**: Security vulnerability, data loss risk, compliance violation (e.g. PII in logs), or will fail in production.
- **MAJOR**: Incorrect behaviour, missing error handling, no tests for public API.
- **MINOR**: Style, naming, missing type hints, weak validation.
- **NIT**: Cosmetic. Would not block a merge.

## Steps

1. Read the target file(s) or diff. Identify language(s) and framework(s).
2. For each logical section, check against the checklist below. Note file and line number.
3. Scan all log, print, and error-output statements for PII (see PII reference below). Note file and line number.
4. Assign a severity to each finding.
5. Output the review in the format specified below.

## Checklist

- [ ] Secrets or credentials hardcoded?
- [ ] SQL or commands built by string concatenation?
- [ ] Input validated and constrained at the boundary?
- [ ] Exceptions caught specifically (not bare/broad catch)?
- [ ] Errors logged with context (not swallowed silently)?
- [ ] Secrets or PII absent from log output?
- [ ] Log/print/error statements free of PII? (BLOCKER if violated — compliance)
- [ ] Public methods/functions have tests?
- [ ] Mutable default arguments used?
- [ ] HTTP calls use TLS and have timeouts set?
- [ ] Unsafe null/Optional access without checking presence?
- [ ] Container images pinned by version or digest (not :latest)?
- [ ] Container runs as non-root user?
- [ ] Health checks / readiness probes defined?
- [ ] Resource requests and limits set (K8s)?
- [ ] Type hints and return types present (Python)?
- [ ] Docstrings on public functions?

## PII reference — what counts as personal data

Any of the following in a log, print, or error-output statement is a compliance violation (BLOCKER):

- Email addresses
- Person names (user-supplied or from database records)
- IP addresses
- Phone numbers
- Authentication tokens, session IDs, or API keys
- Any identifier that can be correlated to a specific person

Safe to log: amounts, currency codes, HTTP status codes, transaction IDs (if opaque/non-correlatable), timestamps, error codes.

## Output format

| # | File:Line | Issue | Severity | Suggested Fix |
|---|-----------|-------|----------|---------------|
| 1 | example.py:3 | Hardcoded API key | BLOCKER | Load from environment variable |

End with a summary line: `X BLOCKER, Y MAJOR, Z MINOR, W NIT`.
