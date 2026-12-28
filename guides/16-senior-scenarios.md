# Guide 16: Senior Spring Backend Scenarios

> **Format:** offline-first capstone. Use the runnable Study Task API as a familiar domain, but do not claim the infrastructure in these answers exists. Every scenario asks for an invariant, failure window, proof, signal, and trade-off.

## How to practice

Spend two minutes clarifying assumptions, five minutes drawing the boundary and data flow, five minutes naming failures/tests/signals, and three minutes defending trade-offs. If a requirement is unknown, state a default and say what information would change it.

## Scenario 1: Duplicate create during a mobile retry

**Prompt:** A mobile client creates a task, loses the response, and retries twice through a load balancer.

**Strong answer outline:** Define a caller-scoped idempotency key and request fingerprint. Store the key and original result behind a unique constraint in the same local transaction as the task. Return the original response for a matching replay, reject mismatched reuse, define an in-progress outcome/retention period, and test races plus timeout-after-commit. Measure duplicate-key/replay rates. Do not say a request ID is automatically an idempotency key.

## Scenario 2: Conflicting task edits

**Prompt:** A manager changes priority while an assignee completes the same task.

**Strong answer outline:** Identify the aggregate/invariant and use the existing optimistic-version concept as a starting point. Return a defined conflict with current representation or refresh guidance. Use a short pessimistic lock/conditional update only if measured contention and critical-section needs justify it. Test concurrent writers against the target database and observe conflict/lock wait rates.

## Scenario 3: New required owner column

**Prompt:** Add `owner_id` to a large task table while older service instances remain online.

**Strong answer outline:** Use expand-contract: nullable/additive column, compatible application reads/writes, bounded backfill, validation, then later constraint and cleanup. Mention migration locks, schema-validation configuration, target-database rehearsal, stop condition, and forward fix. Reject a one-step `NOT NULL` change that breaks old writers.

## Scenario 4: Tenant data exposure

**Prompt:** An authenticated user can guess another tenant's task ID.

**Strong answer outline:** Make tenant/resource ownership part of the service authorization decision after lookup, not just a route role. Decide whether to return `403` or `404` consistently to limit enumeration. Validate issuer/audience/scope in a future resource-server design, test cross-tenant reads/updates/list cursors, audit safely, and avoid logging raw token values.

## Scenario 5: Slow task list after a feature release

**Prompt:** p99 latency grows from 250 ms to 2 s while traffic is stable.

**Strong answer outline:** Compare release timing, endpoint rate/error split, trace spans, query count, query plan, connection-pool waits, payload size, and JVM saturation. Fix a demonstrated N+1/index/payload cause before caching. If caching is justified, state key, TTL, invalidation, failure path, and hit-rate evidence. Add a regression signal to delivery gates.

## Scenario 6: Audit export competes with user traffic

**Prompt:** A CSV export holds connections and slows writes.

**Strong answer outline:** Move long work outside user transactions, paginate/stream with bounded resource use, cap concurrency, define job status/cancellation, and protect primary write capacity. Discuss authorization, data minimization, storage/retention, observability, and why an in-process `@Async` shortcut may not be durable or controllable enough.

## Scenario 7: Security policy change

**Prompt:** Support staff need read-only access for incidents, but must not alter tenant data.

**Strong answer outline:** Define least-privilege scope/role plus object/tenant policy, read-only endpoint/method protection, audit event, time-bounded approval if policy requires it, redaction rules, tests for denied writes and unauthorized tenant access, and alerting for anomalous access. Explain the difference between the current local Basic demo and a future OAuth2 resource-server implementation.

## Scenario 8: Failed migration during release

**Prompt:** A migration has begun and application startup fails on one new instance.

**Strong answer outline:** Stop further rollout, determine schema/version state, protect data and traffic, use the pre-agreed forward-fix versus rollback decision, and preserve evidence. Do not issue destructive rollback commands reflexively. Improve rehearsal, compatibility checks, lock monitoring, and release gates after recovery.

## Scoring card

For every scenario, score 0–2 for: **invariant named**, **authoritative owner**, **failure window**, **test evidence**, **operational signal**, and **trade-off/alternative**. A senior answer makes an explicit distinction between implemented local behavior and future infrastructure design.

## Final interview checkpoint

**Question:** What changes when a Spring backend goes from a learning API to production?

**Answer:** The business rules remain central, but I make persistence, contracts, authorization, performance, operations, and delivery explicit. I use local transactions and constraints for local invariants, stable/idempotent API contracts for retries, least-privilege authorization, measured performance changes, useful signals and runbooks, and compatibility-aware releases. I state the failure window and proof for each choice instead of claiming a framework annotation or future infrastructure solves everything.
