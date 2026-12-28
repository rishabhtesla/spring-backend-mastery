# Senior Spring Backend Interview Playbook

> **Use this with:** [the curriculum map](SENIOR_CURRICULUM.md) and [progress checklist](PROGRESS.md). These are offline-first prompts. They describe decisions to make, not infrastructure already installed in this repository.

## A reliable answer shape

For a backend design question, answer in this order:

1. **Frame the invariant and boundary.** Name the authoritative data owner, user-visible result, and consistency requirement.
2. **Choose a default mechanism.** State the transaction, contract, authorization rule, cache policy, or deployment rule.
3. **Walk the failure window.** Cover duplicate request, concurrent write, timeout, partial rollout, and restart where relevant.
4. **Name proof and visibility.** Give a test, metric, log field, trace, or migration rehearsal that would validate the choice.
5. **State the trade-off.** Describe the cost and when a different choice becomes justified.

A good answer does not begin with a technology list. It starts with the required business effect and makes the mechanism earn its place.

## Six senior answer cards

### Data and transactions

Say which rows participate in one local transaction. For a stale update, prefer an optimistic version check when conflicts are uncommon and the caller can retry or surface `409 Conflict`. Use a short pessimistic lock only when contention is expected and the critical section is small. Explain that a database transaction cannot undo an HTTP call that already succeeded.

### Public API contracts

Define success, validation, conflict, and retry outcomes before controller code. A mutating endpoint needs an idempotency-key lifecycle, request fingerprint policy, stored result, and expiry decision. For a growing list, prefer a stable sort and cursor/keyset pagination when deep offsets become expensive or unstable.

### Security and authorization

Separate authentication from authorization. An OAuth2 resource server validates a token's issuer, audience, signature, time claims, and scopes; domain code still checks ownership or tenant policy. Never answer that a JWT alone makes an endpoint secure.

### Performance and caching

Start with a measured slow path. Check database query count, index use, payload size, downstream latency, and concurrency before introducing a cache. Then say who invalidates the cache, how staleness is bounded, and what happens during a miss storm.

### Operations

Connect a customer symptom to a signal. A rising `5xx` rate, high p95 latency, connection-pool exhaustion, and a long-running migration each need a different first action. Health checks should decide whether to route traffic, not dump secrets or run expensive diagnostics.

### Delivery

Describe an ordered pipeline: format/static checks, unit tests, integration tests, migration rehearsal, package scan, deploy/rollout verification, and rollback criteria. For schema changes, use expand-contract: deploy compatible schema, deploy compatible code, backfill/observe, then remove old paths later.

## Timed drills

### Five-minute drill: duplicate task creation

A client times out after `POST /tasks` and retries. State the request identity, uniqueness constraint, response replay behavior, conflict policy for a reused key with different payload, and the integration test. Do not claim HTTP retries are safe without that state.

### Ten-minute drill: lost update

Two editors complete and reprioritize the same task. Draw the read/version/update sequence. Explain the conflict response, UI or client retry behavior, metrics for conflict rate, and when you would switch from optimistic to a short pessimistic lock.

### Fifteen-minute drill: zero-downtime schema change

Add a required field to a high-traffic table. Explain why a one-step non-null migration can lock or fail existing writes. Give an additive migration, dual-read/write or default strategy, backfill pace, validation, and a later cleanup release.

### Twenty-minute drill: authorization incident

A support endpoint exposed another tenant's tasks. Identify the authorization decision point, audit evidence, containment, token/session considerations, test that should have caught it, and prevention through policy and review. Do not invent a live identity provider configuration for this repository.

## Interview red flags and repairs

| Weak claim | Repair |
|---|---|
| "`@Transactional` makes the whole workflow atomic." | Limit the claim to one database transaction and describe remote side effects separately. |
| "Optimistic locking prevents concurrency problems." | Say it detects conflicting writes; the API and caller must handle the conflict. |
| "We cache the endpoint." | Name key, TTL, invalidation owner, stale-read tolerance, and stampede behavior. |
| "JWT means authorization is done." | Validate token claims and enforce resource/tenant permissions at the decision point. |
| "CI runs tests." | Describe test layers, migration rehearsal, artifact provenance, and rollout gates. |

## Self-review rubric

Score each answer from 0 to 2 for **invariant**, **failure window**, **test evidence**, **operational signal**, and **trade-off**. A 10/10 answer is concise, names limits, and does not claim any roadmap lab is implemented. Rework answers below 7 before moving to the next guide.
