# Beginner Guide: How a Spring Request Flows

## Request flow

```text
HTTP request
  -> SecurityFilterChain
  -> TaskController
  -> Bean Validation
  -> TaskService
  -> TaskRepository
  -> Hibernate/JPA
  -> H2 database
```

When an exception escapes:

```text
TaskNotFoundException
  -> ApiExceptionHandler
  -> RFC-style ProblemDetail response
```

## What Spring creates

You do not call `new TaskController(...)` in production startup. Spring scans configuration, finds component classes, resolves constructor parameters, and builds the object graph.

Constructor injection is still ordinary Java design. Spring automates assembly; interfaces and constructors define dependencies.

## First files to read

1. `SpringBackendMasteryApplication.java`
2. `TaskController.java`
3. `TaskService.java`
4. `StudyTask.java`
5. `TaskRepository.java`
6. `ApiExceptionHandler.java`
7. Tests

## Annotation translation

| Annotation | Meaning here |
|---|---|
| `@SpringBootApplication` | Start auto-configuration and component scanning |
| `@RestController` | Return HTTP response bodies from methods |
| `@Service` | Application-use-case component |
| `@Repository` | Persistence boundary and exception translation marker |
| `@Transactional` | Run method in one database transaction |
| `@Valid` | Validate request object before method body |
| `@Entity` | Persist object through JPA/Hibernate |
| `@ConfigurationProperties` | Bind external settings to a typed object |

Annotations do not replace understanding. Each chapter explains which framework mechanism processes its annotation.
