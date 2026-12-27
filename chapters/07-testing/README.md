# Chapter 07: Testing

## Code

- [Plain unit test](../../src/test/java/com/rishabh/springmastery/application/TaskServiceTest.java)
- [Repository integration test](../../src/test/java/com/rishabh/springmastery/infrastructure/TaskRepositoryTest.java)
- [Real HTTP integration test](../../src/test/java/com/rishabh/springmastery/integration/TaskApiIntegrationTest.java)

## Test pyramid by boundary

`TaskServiceTest` uses Mockito and no Spring context. It proves use-case decisions and that rejected work does not cross persistence/event boundaries.

`TaskRepositoryTest` starts Spring/JPA/H2 and proves mappings plus generated query behavior.

`TaskApiIntegrationTest` starts a real random-port server and exercises security, JSON, validation, MVC, transactions and persistence through Java HttpClient.

One test type cannot prove every boundary. Mocking a repository does not prove SQL mapping; a full integration test is too slow/noisy for every branch.

## Break/fix

Change the repository method name so its order differs. Unit tests still pass; repository/integration tests reveal the persistence contract failure.
