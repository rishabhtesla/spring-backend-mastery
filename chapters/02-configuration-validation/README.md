# Chapter 02: Configuration and Validation

## Code

- [Typed settings](../../src/main/java/com/rishabh/springmastery/config/StudyProperties.java)
- [External YAML](../../src/main/resources/application.yml)
- [HTTP request validation](../../src/main/java/com/rishabh/springmastery/web/CreateTaskRequest.java)

## Two validation boundaries

Configuration validation protects application startup. `StudyProperties` rejects an impossible maximum or priority before requests are accepted.

Bean Validation protects untrusted HTTP input. `@Valid` asks Spring MVC to invoke the validator before entering `TaskController.create`. Domain validation still remains in `StudyTask`, because entities can be created outside HTTP.

```text
application.yml -> ConfigurationProperties binding -> startup validation
JSON request     -> Jackson/Pydantic-like binding -> Bean Validation -> controller
service call     -> domain constructor validation
```

## Break/fix

Set `study.default-priority: 9` and start the application. Observe fail-fast startup. Then remove domain validation and construct a task directly in a unit test to see why HTTP validation alone is insufficient.
