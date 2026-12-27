# Commenting Guide

Comments explain framework lifecycle and business invariants.

Good:

```java
// The transaction includes both persistence and event publication. This local
// event is synchronous; a durable cross-service event requires an outbox later.
repository.save(task);
events.taskCreated(task.getId());
```

Avoid comments that merely restate annotations, such as `// This is a service` above `@Service`.
