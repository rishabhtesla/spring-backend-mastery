# Chapter 01: IoC and Dependency Injection

## Code

- [Application entry](../../src/main/java/com/rishabh/springmastery/SpringBackendMasteryApplication.java)
- [Task service constructor injection](../../src/main/java/com/rishabh/springmastery/application/TaskService.java)
- [Application-owned event port](../../src/main/java/com/rishabh/springmastery/application/TaskEventPublisher.java)
- [Unit tests](../../src/test/java/com/rishabh/springmastery/application/TaskServiceTest.java)

## Problem

If `TaskService` constructs a JPA repository or Spring event publisher internally, business logic becomes tied to infrastructure and difficult to test. Constructor injection makes required collaborators explicit.

## Mechanism

Spring scans components and repository interfaces, creates beans, resolves the `TaskService` constructor, and stores the resulting service in the application context. IoC means the container controls construction. DI is the mechanism that supplies collaborators.

The application owns `TaskEventPublisher`; Spring's event API is hidden behind an adapter. This is dependency inversion: high-level policy does not import its infrastructure implementation.

## Break/fix

Construct `SpringTaskEventPublisher` inside `TaskService`. Attempt the unit test without starting Spring. Restore constructor injection when you see the coupling.
