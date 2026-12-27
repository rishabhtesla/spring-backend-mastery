# Chapter 05: JPA and Hibernate

## Code

- [Entity](../../src/main/java/com/rishabh/springmastery/domain/StudyTask.java)
- [Spring Data repository](../../src/main/java/com/rishabh/springmastery/domain/TaskRepository.java)
- [Repository integration test](../../src/test/java/com/rishabh/springmastery/infrastructure/TaskRepositoryTest.java)

## Layers

JPA defines persistence APIs and mapping annotations. Hibernate is the provider implementing them and generating SQL. Spring Data JPA creates repository implementations and query methods on top.

`StudyTask` has an ID, columns, and `@Version` for optimistic locking. Its protected no-argument constructor exists for JPA; application code uses `create` to protect invariants.

Within a persistence context, a loaded entity is managed. Hibernate dirty checking compares tracked state and sends SQL on flush/commit. This explains why `TaskService.complete` does not call save after changing a managed entity.

`open-in-view` is disabled so web rendering cannot trigger hidden lazy queries after the service transaction.

## Break/fix

Remove `@Version` and explain how two concurrent updates can overwrite each other without detection.
