# Chapter 06: Transactions and Events

## Code

- [Transactional service](../../src/main/java/com/rishabh/springmastery/application/TaskService.java)
- [Event port](../../src/main/java/com/rishabh/springmastery/application/TaskEventPublisher.java)
- [Spring adapter](../../src/main/java/com/rishabh/springmastery/infrastructure/SpringTaskEventPublisher.java)
- [Listener](../../src/main/java/com/rishabh/springmastery/infrastructure/TaskEventLogListener.java)

## Transaction boundary

`@Transactional` is processed by a Spring proxy around public service methods. On unchecked failure, the transaction rolls back by default. Internal self-invocation does not cross the proxy and therefore does not start a new annotation-driven transaction.

The local Spring event is synchronous by default. Publishing it does not make it durable. If another service must eventually receive an event despite process failure, Learning 07 will use an outbox pattern.

## Event timing caution

If a synchronous listener throws, it can fail the surrounding transaction. Decide whether that is desired. `@TransactionalEventListener(AFTER_COMMIT)` changes timing but still does not provide durable cross-process delivery.

## Break/fix

Move remote network I/O into the transaction. Explain lock duration, ambiguous failure, and why database rollback cannot undo a completed remote side effect.
