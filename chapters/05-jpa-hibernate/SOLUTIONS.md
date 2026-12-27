# Solution Notes

## Exercise 1: Lazy child notes

Introduce a child entity with its own ID and an owning foreign key. Keep the collection private and mutate it through an entity method:

```java
@OneToMany(mappedBy = "task", cascade = CascadeType.ALL, orphanRemoval = true)
private List<TaskNote> notes = new ArrayList<>();

public void addNote(String text) {
    notes.add(TaskNote.create(this, text));
}
```

Do not serialize this entity collection directly from a controller. Load the data required by the use case inside a transaction, then map it to a DTO. Compare SQL logs for a list of tasks with and without notes to recognize an N+1 query.

## Exercise 2: Query by topic and completion

Add this repository method:

```java
List<StudyTask> findByTopicAndCompletedOrderByPriorityDesc(
        String topic,
        boolean completed);
```

Write an integration test that saves multiple topics and states, flushes them, calls the method, and asserts both filtering and ordering. The method name is executable query configuration, so a test must prove its generated behavior.

## Exercise 3: Production migration plan

Do not use `ddl-auto=update` as a production migration system. A concrete Flyway progression is:

1. Add `org.flywaydb:flyway-core` and the database-specific Flyway module.
2. Set Hibernate schema behavior to `validate` in the production profile.
3. Create `src/main/resources/db/migration/V1__create_study_task.sql` containing the current table and constraints.
4. Start with an empty database and confirm Flyway applies V1.
5. Add `V2__add_due_date.sql` rather than editing V1 after it has shipped.
6. Test migration from a V1 database to V2 and test application startup against the migrated schema.

This repository keeps H2 `create-drop` only for the current disposable learning tests. Flyway and PostgreSQL/Testcontainers remain a later implemented milestone, so this exercise is a design walkthrough rather than a claim that migrations are already present.
