# Learning 06: Spring Backend Mastery

A runnable Spring backend textbook. One Study Task API connects dependency injection, configuration, validation, REST, error handling, JPA/Hibernate, transactions, events, testing, security and observability without introducing microservices too early. The runnable foundation is paired with an offline-first senior curriculum that explains production decisions without pretending its future infrastructure is already wired in.

## Start here

Read [BEGINNER_GUIDE.md](BEGINNER_GUIDE.md), then use [CODE_INDEX.md](CODE_INDEX.md) to find source quickly.

```bash
./scripts/doctor
./scripts/test
./scripts/run
```

The application starts on `http://localhost:8080`.

```bash
curl http://localhost:8080/actuator/health
curl -u learner:learn-local-only http://localhost:8080/api/tasks
```

## Learning order

| Chapter | Main question |
|---|---|
| [01 IoC and DI](chapters/01-ioc-dependency-injection/README.md) | Who creates objects and supplies dependencies? |
| [02 Configuration and validation](chapters/02-configuration-validation/README.md) | Where should external settings and input rules live? |
| [03 REST and MVC](chapters/03-rest-mvc/README.md) | How does HTTP become a typed application call? |
| [04 Error handling](chapters/04-error-handling/README.md) | How do domain failures become stable HTTP errors? |
| [05 JPA and Hibernate](chapters/05-jpa-hibernate/README.md) | How do entities, repositories and SQL persistence interact? |
| [06 Transactions and events](chapters/06-transactions-events/README.md) | What work must succeed or roll back together? |
| [07 Testing](chapters/07-testing/README.md) | Which test boundary proves which behavior? |
| [08 Security](chapters/08-security/README.md) | How are authentication and authorization separated? |
| [09 Observability](chapters/09-observability/README.md) | How do health, metrics and request IDs expose runtime behavior? |

## Senior offline-first curriculum

The following guides are written study material. They add no production dependencies, live services, credentials, or generated artifacts to the runnable application.

- [Senior curriculum map](SENIOR_CURRICULUM.md): sequence, implementation boundaries, and evidence ladder.
- [Senior interview playbook](SENIOR_PLAYBOOK.md): answer framework, timed drills, and review rubric.
- [Senior progress checklist](PROGRESS.md): observable completion criteria.
- Guides: [production data](guides/10-production-data-transactions.md), [API contracts](guides/11-api-contracts-versioning.md), [OAuth2 authorization](guides/12-security-oauth2-authorization.md), [caching and performance](guides/13-caching-performance.md), [operations](guides/14-operations-observability.md), [delivery and CI](guides/15-delivery-ci.md), and [senior scenarios](guides/16-senior-scenarios.md).

## Scope

This is a single-service foundation. The canonical microservices continuation is [Spring Microservices Masterclass](../spring-microservices-masterclass/README.md), which covers order-to-inventory semantics, durable-data design, outbox/inbox, saga, platform, and delivery guidance. Kafka, RabbitMQ, SQS, CDC, and broker-specific delivery depth belong in [Event-Driven Systems](../event-driven-systems/README.md). SOAP and Apache Camel remain roadmap chapters until they have real runnable integrations.
