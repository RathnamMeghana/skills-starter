# Operation Guardrail - Starter Kit

Plain-text starter files for the half-day team sprint. Everything here is
ASCII, so you can copy it straight into your editor without the smart quotes
and em-dashes that sneak in when you paste from Word.

## What's inside

    vault/                     The "cursed" service you audit in Round 3
      UserController.java        Spring Boot controller (planted defects)
      payments.py                Python payments module (planted defects)
      Dockerfile                 Container build (planted defects)
      deployment.yaml            Kubernetes Deployment (planted defects)
      secrets.env                Dummy secrets - here on purpose, do NOT ship it

    starter-templates/         Copy these into your own repo
      steering-standards.md      -> put at  .kiro/steering/standards.md
      SKILL.md                   -> put at  .kiro/skills/<your-skill>/SKILL.md
      GAUNTLET.md                -> put at  repo root as GAUNTLET.md

## How to use

1. Copy the `vault/` folder into a fresh git repo.
2. Copy the templates into the `.kiro/` locations shown above and fill them in
   during Rounds 1 and 2.
3. In Round 3, point your steering + skill (via the Kiro CLI) at `vault/` and
   record every defect you catch in GAUNTLET.md.

The `vault/` code is meant to be wrong. Don't fix it by eye - let your
guardrails find the problems first, then fix with intent.
