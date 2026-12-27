# Learning 06: Spring Backend Mastery

A beginner-oriented, runnable Spring backend textbook. One Study Task API connects dependency injection, configuration, validation, REST, error handling, JPA/Hibernate, transactions, events, testing, security and observability without introducing microservices too early.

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

## Scope

This is a single-service foundation. Learning 07 will introduce Spring Microservices, Eureka, Gateway, Config Server, resilience, Kafka, Saga, outbox, tracing, Docker and Kubernetes. SOAP and Apache Camel remain roadmap chapters until they have real runnable integrations.
