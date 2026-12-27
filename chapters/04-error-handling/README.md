# Chapter 04: Error Handling

## Code

- [Domain/application exceptions](../../src/main/java/com/rishabh/springmastery/application/TaskNotFoundException.java)
- [Global HTTP translation](../../src/main/java/com/rishabh/springmastery/web/ApiExceptionHandler.java)
- [Integration assertions](../../src/test/java/com/rishabh/springmastery/integration/TaskApiIntegrationTest.java)

## Boundary translation

Application code throws errors meaningful to the use case. `@RestControllerAdvice` converts them to stable HTTP `ProblemDetail` responses. Controllers do not repeat try/catch blocks.

```text
TaskNotFoundException -> 404
TooManyOpenTasksException -> 409
MethodArgumentNotValidException -> 400
unexpected exception -> framework 500 (and operational logging)
```

Do not expose stack traces, database messages, SQL, or secrets to clients. Preserve internal causes in logs while returning a stable external contract.

## Break/fix

Catch every RuntimeException in the controller and return 400. Explain why this misclassifies programming defects and infrastructure outages as client errors.
