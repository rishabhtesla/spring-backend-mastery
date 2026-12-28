# Guide 15: Delivery, CI, and Safe Change Management

> **Format:** written, offline-first guide. **Current code:** local Maven scripts run tests and local Markdown-link validation. **Not implemented by this guide:** a hosted CI system, container image, artifact registry, deployment target, scanner integration, PostgreSQL migration pipeline, or credentials.

## Outcome

Design a delivery pipeline that turns a source change into evidence, not just a green build. Explain how database/API compatibility, artifact provenance, rollout checks, and rollback decisions reduce risk.

## 15.1 Separate feedback speed from confidence

A useful pipeline orders checks so cheap, deterministic failures happen first and expensive environment checks run only when useful.

```text
format/static checks
-> unit tests
-> package and dependency/license/secret policy checks
-> integration tests
-> target-database migration rehearsal
-> artifact/image provenance checks
-> staged rollout verification
-> post-release SLO and business-invariant checks
```

The current repository can run local tests and link validation. The later stages are a design for future implementation, not a claim that CI, scanners, or deployment infrastructure exists here.

## 15.2 Test at the correct boundary

| Layer | Proves | Does not prove |
|---|---|---|
| Unit test | Domain rule and branch behavior | Framework wiring or database semantics |
| Controller/security test | HTTP/error/authorization mapping | Target database locking and migration behavior |
| Repository integration test | ORM query and constraint behavior | Production-like engine unless it uses the target DB |
| Migration rehearsal | Old schema to new schema compatibility | Traffic/load impact by itself |
| End-to-end smoke | Deployed route can serve a safe request | All failure/recovery conditions |
| Contract test | Consumer/provider expectations | Full production availability |

A failed test should give a fast signal about a named risk. Avoid a single giant smoke test that obscures whether the error is validation, migration, network, or deployment.

## 15.3 Ship schema and API changes safely

Use expand-contract for independently deployed clients and application versions:

1. **Expand:** add compatible schema/field/index/endpoint behavior.
2. **Deploy compatible code:** read old and new representations where required; write the new one safely.
3. **Backfill and observe:** use bounded batches, metrics, and validation queries.
4. **Switch:** move readers/clients after compatibility evidence.
5. **Contract later:** remove old behavior only after the support window and rollback horizon.

A database migration that has committed cannot always be safely rolled back. Prefer a tested forward fix if data has already been written under the new schema. Define a stop condition before the release, such as migration lock time, error rate, or validation mismatch.

## 15.4 Supply-chain and secret boundaries

Pin and review dependencies according to organization policy, generate an inventory/SBOM where appropriate, and scan source/configuration for accidental secrets. These controls complement code review; they do not replace authorization, runtime patching, or provenance. Build artifacts should contain no development passwords, environment-specific tokens, or `.env` files. CI logs need the same redaction rules as application logs.

Use least-privilege, short-lived credentials in a real delivery environment. This guide does not create any credential or cloud integration.

## 15.5 Release checklist

- Is the API/schema change backward compatible during the rollout window?
- Are migration timing, lock, backup/restore, and forward-fix plans reviewed?
- Are test evidence and artifact identity attached to the release?
- Is there a safe canary/staged plan and a measured success criterion?
- Which dashboards, alerts, and business invariants will be watched?
- Who owns the decision to pause, roll back application code, or apply a forward migration?

## Interview checkpoint

**Question:** How do you release a schema change without downtime?

**Answer:** I use an expand-contract sequence: add a compatible schema change, deploy code that tolerates both forms, backfill and validate under observation, switch reads after evidence, and remove old compatibility later. I rehearse migration from the previous version against the target database, define lock/error stop conditions, and prefer a forward fix if new data has already been written. A green unit suite alone does not prove migration safety.

## Practice and review

Design the pipeline for adding a required task owner. List the exact tests, migration rehearsal, release gates, metrics, and rollback/forward-fix choices. Identify one stage that is currently executable locally and label all others as future delivery work.
