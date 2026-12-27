# Spring Backend Code Index

| Topic | Main source | Main test |
|---|---|---|
| Application startup | `SpringBackendMasteryApplication.java` | `TaskApiIntegrationTest` |
| Configuration properties | `StudyProperties.java` | integration startup |
| Domain entity | `StudyTask.java` | `TaskRepositoryTest` |
| Repository | `TaskRepository.java` | `TaskRepositoryTest` |
| Service and transaction | `TaskService.java` | `TaskServiceTest` |
| Event abstraction | `TaskEventPublisher.java` | `TaskServiceTest` |
| Spring event adapter | `SpringTaskEventPublisher.java` | integration startup |
| REST controller | `TaskController.java` | `TaskApiIntegrationTest` |
| Request/response DTOs | `CreateTaskRequest.java`, `TaskResponse.java` | `TaskApiIntegrationTest` |
| Error contract | `ApiExceptionHandler.java` | `TaskApiIntegrationTest` |
| Security | `SecurityConfiguration.java` | `TaskApiIntegrationTest` |
| Request correlation | `RequestIdFilter.java` | `TaskApiIntegrationTest` |
