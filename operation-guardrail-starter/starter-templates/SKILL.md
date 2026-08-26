---
name: pr-reviewer
description: >
  Reviews a code diff for security, testing, error-handling and naming issues.
  Use when the user asks to review a change, PR, or diff before merge.
---
# PR Reviewer

## When to use
When someone wants a change, PR, or diff checked against the team's standards
before it is merged.

## Steps
1. Read the diff. Identify the language(s) and the surface area of change.
2. For each hunk, check against the checklist below and note file:line.
3. Assign a severity: BLOCKER / MAJOR / MINOR / NIT.
4. Output a markdown review, grouped by severity, each with a suggested fix.

## Checklist
- Secrets or credentials introduced?      - Input validated at the boundary?
- Exceptions swallowed or unlogged?       - Tests added or updated?
- SQL/command built by concatenation?     - Naming clear and consistent?

## Output
A markdown review grouped by severity. Each finding names the file and line,
explains the risk in one sentence, and proposes a concrete fix.
