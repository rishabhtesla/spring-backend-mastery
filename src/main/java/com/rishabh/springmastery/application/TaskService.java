package com.rishabh.springmastery.application;

import com.rishabh.springmastery.config.StudyProperties;
import com.rishabh.springmastery.domain.StudyTask;
import com.rishabh.springmastery.domain.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

/** Application use cases and transaction boundaries for study tasks. */
@Service
public class TaskService {
    private final TaskRepository repository;
    private final TaskEventPublisher events;
    private final StudyProperties properties;

    public TaskService(TaskRepository repository,
                       TaskEventPublisher events,
                       StudyProperties properties) {
        this.repository = Objects.requireNonNull(repository);
        this.events = Objects.requireNonNull(events);
        this.properties = Objects.requireNonNull(properties);
    }

    /** Creates one validated task, enforcing configured work-in-progress capacity. */
    @Transactional
    public StudyTask create(String title, String topic, Integer requestedPriority) {
        if (repository.countByCompletedFalse() >= properties.maximumOpenTasks()) {
            throw new TooManyOpenTasksException(properties.maximumOpenTasks());
        }
        int priority = requestedPriority == null ? properties.defaultPriority() : requestedPriority;
        StudyTask saved = repository.save(StudyTask.create(title, topic, priority));

        // Spring application events are local and synchronous by default. They are
        // useful for decoupling local listeners, but not a durable integration event.
        events.taskCreated(saved.getId(), saved.getTitle());
        return saved;
    }

    /** Completes a managed entity; repeated completion keeps the same final state. */
    @Transactional
    public StudyTask complete(Long id) {
        StudyTask task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
        task.complete();
        // JPA dirty checking writes the changed entity at flush/commit; an explicit
        // save is unnecessary for this managed entity inside the transaction.
        events.taskCompleted(task.getId());
        return task;
    }

    /** Returns a read-only ordered snapshot for API mapping. */
    @Transactional(readOnly = true)
    public List<StudyTask> list() {
        return repository.findAllByOrderByCompletedAscPriorityDescIdAsc();
    }
}
