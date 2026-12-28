# Spring Backend Roadmap

## Implemented foundation

- [x] IoC and constructor dependency injection
- [x] Typed external configuration
- [x] Bean Validation
- [x] Spring MVC REST controller
- [x] ProblemDetail exception contract
- [x] JPA/Hibernate entity and repository
- [x] Service transaction boundary
- [x] Application event abstraction
- [x] Unit, repository, controller and full integration tests
- [x] Basic authentication and endpoint authorization
- [x] Actuator health/metrics and request IDs

## Written senior curriculum

- [x] Production data, transaction, locking, and migration design guide
- [x] API contract, versioning, idempotency, and pagination guide
- [x] OAuth2 resource-server authorization design guide
- [x] Caching/performance, operations/observability, and delivery/CI guides
- [x] Senior scenario playbook and progress checklist

These checks mean the written, offline-first curriculum exists. They do not mark the corresponding infrastructure as runnable. See [Senior Curriculum](SENIOR_CURRICULUM.md) for the boundary and [Progress](PROGRESS.md) for study evidence.

## Next backend depth

- [ ] PostgreSQL with Testcontainers
- [ ] Flyway migrations
- [ ] Optimistic-lock conflict handling
- [ ] Pagination and query specifications
- [ ] Caching and invalidation
- [ ] Scheduling and asynchronous work
- [ ] Java 11 RestClient integration
- [ ] OAuth2 resource server
- [ ] SOAP endpoint/client
- [ ] Apache Camel EIP routes
- [ ] OpenAPI examples
- [ ] Docker image and CI quality gates

## Separate Learning 07

Microservices, service discovery, gateway, centralized configuration, resilience, messaging, distributed consistency and tracing belong in the dedicated Spring Microservices repository.
