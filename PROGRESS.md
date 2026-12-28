# Senior Backend Progress

Use this checklist after the runnable foundation. A checked box means you can explain the decision, failure mode, and validation evidence without notes. It does **not** mean the roadmap infrastructure has been added to the application.

## Baseline

- [ ] I can point to the current H2/JPA transaction boundary and explain why it is local.
- [ ] I can distinguish the implemented request ID and Actuator endpoints from a full production observability stack.
- [ ] I can explain why the local HTTP Basic user is a teaching mechanism rather than a production identity design.
- [ ] I have read [the curriculum map](SENIOR_CURRICULUM.md) and chosen a scenario to carry through the guides.

## Guide 10: production data

- [ ] I can choose optimistic versus pessimistic locking from contention and recovery behavior.
- [ ] I have written an expand-contract migration sequence with a rollback/forward-fix decision.
- [ ] I can name a PostgreSQL/Testcontainers test that would catch a difference from the current H2 learning setup.

## Guide 11: API evolution

- [ ] I can define an idempotency key, payload mismatch policy, retention, and response replay rule.
- [ ] I can contrast offset and cursor pagination under concurrent inserts.
- [ ] I have designed a compatible contract change and a deprecation signal.

## Guide 12: authorization

- [ ] I can separate OAuth2 authorization server, OIDC identity provider, and resource server roles.
- [ ] I have written a scope/role/tenant authorization matrix for one endpoint.
- [ ] I can identify token-validation and object-level authorization tests.

## Guide 13: performance

- [ ] I have a measurement hypothesis before adding a cache.
- [ ] I can state cache key, TTL, invalidation owner, stale-read tolerance, and stampede control.
- [ ] I can distinguish an N+1 query, missing index, oversized response, and exhausted pool from metrics/traces.

## Guide 14: operations

- [ ] I can trace a request from correlation ID to log, metric, and trace fields.
- [ ] I have written alert conditions that distinguish traffic growth from dependency failure.
- [ ] I can explain readiness, liveness, and safe diagnostic exposure.

## Guide 15: delivery

- [ ] I can order local checks, tests, migration rehearsal, artifact checks, rollout verification, and rollback criteria.
- [ ] I have a safe plan for a backward-compatible database and API release.
- [ ] I can explain why a failed migration usually needs a forward fix rather than destructive rollback.

## Guide 16: senior scenarios

- [ ] I have completed each timed scenario in [the senior guide](guides/16-senior-scenarios.md).
- [ ] I can make assumptions explicit when requirements are incomplete.
- [ ] I can name an alternative design and the evidence that would change my choice.

## Evidence log

For each completed guide, record: **date**, **scenario**, **invariant**, **chosen mechanism**, **failure window**, **test**, **signal**, and **trade-off**. Revisit this log after one day, one week, and one month. If an answer drifts into an unimplemented feature, label it as a future lab rather than a current capability.
