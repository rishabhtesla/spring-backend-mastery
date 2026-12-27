# Chapter 03: REST and Spring MVC

## Code

- [Controller](../../src/main/java/com/rishabh/springmastery/web/TaskController.java)
- [Input DTO](../../src/main/java/com/rishabh/springmastery/web/CreateTaskRequest.java)
- [Output DTO](../../src/main/java/com/rishabh/springmastery/web/TaskResponse.java)
- [HTTP integration test](../../src/test/java/com/rishabh/springmastery/integration/TaskApiIntegrationTest.java)

## Request lifecycle

`DispatcherServlet` receives the request, finds a controller mapping, converts JSON through Jackson, validates the DTO, resolves method arguments, calls the controller, and converts the returned DTO to JSON.

The controller remains thin: transport translation and delegation. Business rules and transactions stay in `TaskService`.

Entities are not returned directly. DTOs prevent lazy-loading surprises, accidental internal-field exposure, and API coupling to schema refactors.

## HTTP contract

- `POST /api/tasks` returns 201.
- `GET /api/tasks` returns ordered tasks.
- `POST /api/tasks/{id}/complete` is idempotent in domain effect.

## Break/fix

Return `StudyTask` directly. Add a persistence-only field and observe how it can unintentionally become API surface.
