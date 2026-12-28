# Senior Spring Backend Curriculum

> **Format:** offline-first interview curriculum. The existing Study Task API remains the runnable single-service foundation. The material below is written guidance, design practice, and review work. It does not add PostgreSQL, Flyway, OAuth2, containers, cloud services, or live credentials to the application.

## Purpose and starting point

This path turns the runnable foundation into a production-design discussion. Read the existing chapters first, especially [JPA and Hibernate](chapters/05-jpa-hibernate/README.md), [transactions and events](chapters/06-transactions-events/README.md), [security](chapters/08-security/README.md), and [observability](chapters/09-observability/README.md). The current code intentionally uses disposable H2 data, local HTTP Basic authentication, Actuator, a request ID filter, and a local Spring event adapter. Those are teaching anchors, not claims that the advanced infrastructure below is wired in.

## Curriculum map

| Sequence | Written guide | Senior outcome | Evidence to produce |
|---|---|---|---|
| 10 | [Production data, transactions, locking, and migrations](guides/10-production-data-transactions.md) | Choose transaction, isolation, locking, and migration boundaries | A migration and concurrency decision record |
| 11 | [API contracts, versioning, idempotency, and pagination](guides/11-api-contracts-versioning.md) | Keep public HTTP contracts stable under retries and growth | A request/response and error-contract sketch |
| 12 | [OAuth2 resource-server authorization](guides/12-security-oauth2-authorization.md) | Separate identity, token validation, and domain permission checks | An authorization matrix and threat review |
| 13 | [Caching and performance](guides/13-caching-performance.md) | Measure a bottleneck before choosing a cache or query change | A load hypothesis, metric plan, and invalidation rule |
| 14 | [Operations and observability](guides/14-operations-observability.md) | Diagnose an API using logs, metrics, traces, and runbooks | A dashboard and alert design on paper |
| 15 | [Delivery and CI](guides/15-delivery-ci.md) | Build a change pipeline with safe schema evolution and rollback | A pipeline and expand-contract release plan |
| 16 | [Senior backend scenarios](guides/16-senior-scenarios.md) | Defend trade-offs under ambiguity and failure | Timed architecture answers with assumptions stated |

## Study contract

1. Treat each guide as a **written lab**. Use a notebook, local diagrams, or a scratch branch only if you choose. Nothing requires a running database, identity provider, cloud account, broker, or credential.
2. Start from an invariant. For example, a task completion must not be overwritten by a stale editor, and a duplicate create request must not create a second task.
3. State the failure window before naming a framework feature. A lock, `@Transactional`, cache, or JWT only solves a specific window.
4. Name the current repository boundary in every answer. H2 and local Basic auth are implemented here; PostgreSQL migrations and OAuth2 are design targets, not implemented features.
5. Finish each guide's interview prompt aloud in one minute, then give the longer trade-off answer.

## Competency ladder

| Level | What the learner can do |
|---|---|
| Explain | Define the mechanism and its limit without claiming stronger guarantees. |
| Design | Choose a default and name the data, timeout, consistency, or security assumption behind it. |
| Test | Describe the exact unit, integration, migration, or failure test that would prove the design. |
| Operate | Identify the observable signal, alert threshold, owner, and safe first response. |
| Challenge | Explain when a simpler design is preferable and what evidence would change the decision. |

## Deliberate boundaries

This repository is for a single Spring backend. Cross-service delivery, outbox relay behavior, consumer inboxes, broker retries, and distributed workflows continue in the canonical [Spring Microservices Masterclass](../spring-microservices-masterclass/README.md). Kafka, RabbitMQ, SQS, CDC, and broker-specific operations belong in [Event-Driven Systems](../event-driven-systems/README.md). Keeping those boundaries prevents a local transaction guide from implying a distributed transaction.

## Suggested cadence

Spend one short session reading a guide and one separate session producing its evidence. At the end of guides 10, 12, 14, and 16, repeat the prior guide's interview answer without notes. Use [Senior Backend Progress](PROGRESS.md) to record only work you can explain and defend.
