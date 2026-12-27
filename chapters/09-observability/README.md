# Chapter 09: Observability

## Code

- [Request ID filter](../../src/main/java/com/rishabh/springmastery/web/RequestIdFilter.java)
- [Event log listener](../../src/main/java/com/rishabh/springmastery/infrastructure/TaskEventLogListener.java)
- [Actuator configuration](../../src/main/resources/application.yml)
- [Request-ID integration assertion](../../src/test/java/com/rishabh/springmastery/integration/TaskApiIntegrationTest.java)

## Three signals

- Logs explain discrete events with request/task context.
- Metrics aggregate rates, latency, errors and capacity.
- Traces connect work across boundaries.

Actuator exposes health and metrics. `RequestIdFilter` accepts or creates a request ID, adds it to MDC, returns it as a response header, and clears MDC because servlet threads are reused.

A health endpoint should report whether the instance can serve traffic. Do not put slow dependency calls or sensitive details into public health output.

## Break/fix

Remove MDC cleanup. Explain how a reused servlet thread can attach a previous request's ID to unrelated logs.
