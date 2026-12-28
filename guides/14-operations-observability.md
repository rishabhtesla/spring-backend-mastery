# Guide 14: Operations and Observability

> **Format:** written, offline-first guide. **Current code:** Actuator health/metrics and a request-ID filter are runnable teaching features. **Not implemented by this guide:** centralized logs, tracing backend, metrics backend, dashboards, alert delivery, service-level objectives, or cloud monitoring.

## Outcome

Turn a customer symptom into a diagnosable signal path. Design observability that protects data, supports decisions, and identifies the owner and first action for an alert.

## 14.1 Correlate the three signals

| Signal | Best for | Do not use it as |
|---|---|---|
| Structured logs | Exact events, decisions, errors, IDs | An unbounded metrics store or secret dump |
| Metrics | Rates, latency distributions, saturation, trends | Per-user or high-cardinality event search |
| Traces | Cross-boundary request timing and causal path | A substitute for a clear error contract |

The existing filter adds or creates a request ID and clears MDC after the request. A production design should decide which correlation ID flows across HTTP calls, background work, and audit records. Use stable fields such as operation, outcome, HTTP status, tenant-safe identifier, and error category. Never put credentials, raw tokens, unnecessary personal data, or high-cardinality payloads in labels.

## 14.2 Health is a routing decision

Liveness answers whether a process should be restarted. Readiness answers whether an instance should receive traffic. Startup answers whether initialization is complete. These are different questions.

A health endpoint must not expose secrets, full stack traces, connection strings, or expensive dependency probes to the public Internet. A dependency can be degraded while the service still serves some traffic. Define which dependencies are required for each endpoint and avoid a single binary health result that hides useful behavior.

## 14.3 Build a dashboard from a request path

For a mutating endpoint, start with this path:

```text
request accepted -> validation -> authorization -> database transaction -> response
```

Measure rate, success/4xx/5xx split, p50/p95/p99 latency, active/pending DB connections, transaction time, lock/conflict count, JVM/process saturation, and downstream latency when present. Pair every chart with a decision: who watches it, what normal looks like, and what action follows a breach.

For example, high latency with low CPU and rising pending connections points toward pool/database pressure. High 4xx after a deployment may be an expected client-contract break, not server failure. A flat request rate with rising 5xx suggests a dependency or application fault.

## 14.4 Alert on symptoms and burn, not every metric

| Alert candidate | Trigger shape | First safe response |
|---|---|---|
| Availability | Sustained server-error ratio over traffic floor | Correlate recent release, dependency, and error class; mitigate/roll back safely |
| Latency | p95/p99 breach with meaningful request volume | Split trace/metrics by endpoint and dependency; protect capacity |
| Saturation | Pool queue, memory, CPU, or thread exhaustion trend | Shed load or scale only after confirming the constrained resource |
| Data correctness | Conflict, duplicate-key, reconciliation, or migration failure spike | Pause risky operation; inspect invariant and recent schema/app change |
| Security | Authorization denial anomaly or audit-policy event | Contain access, preserve evidence, rotate only through approved procedure |

Avoid paging on every single failed request. Use a documented error budget or user-impact threshold where the environment supports it. Preserve a low-noise audit trail for incidents.

## 14.5 Incident note template

Record **start time**, **customer symptom**, **scope**, **correlation IDs**, **current hypothesis**, **metrics/logs/traces consulted**, **mitigation**, **owner**, **next update**, and **follow-up test or guardrail**. State unknowns clearly. Do not paste secrets or raw production records into tickets.

## Interview checkpoint

**Question:** A task endpoint's p99 latency doubles after release. What do you do?

**Answer:** I first confirm user impact and compare endpoint rate, status split, trace timing, database pool waits, query count, and resource saturation before changing anything. I correlate with the release and use the request ID to inspect representative failures safely. If the release is clearly harmful, I use the documented mitigation or rollback path. Then I add a regression test, metric, or rollout gate for the proven cause rather than guessing that more logging or a cache will fix it.

## Practice and review

Write a one-page runbook for a rise in task-completion conflicts. Include customer effect, signals, threshold, likely causes, first safe actions, escalation, and a follow-up change. Mark which signals exist in the runnable app and which would require a future observability lab.
