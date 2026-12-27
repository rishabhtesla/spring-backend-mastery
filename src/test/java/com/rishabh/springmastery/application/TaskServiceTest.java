package com.rishabh.springmastery.application;

import com.rishabh.springmastery.config.StudyProperties;
import com.rishabh.springmastery.domain.StudyTask;
import com.rishabh.springmastery.domain.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock TaskRepository repository;
    @Mock TaskEventPublisher events;

    @Test
    void createUsesConfiguredDefaultAndPublishesAfterPersistence() {
        StudyProperties properties = new StudyProperties(20, 3);
        TaskService service = new TaskService(repository, events, properties);
        when(repository.countByCompletedFalse()).thenReturn(0L);
        when(repository.save(any(StudyTask.class))).thenAnswer(invocation -> invocation.getArgument(0));

        StudyTask created = service.create("Read transactions", "Spring", null);

        assertEquals(3, created.getPriority());
        verify(repository).save(created);
        verify(events).taskCreated(created.getId(), created.getTitle());
    }

    @Test
    void capacityFailureDoesNotPersistOrPublish() {
        StudyProperties properties = new StudyProperties(1, 3);
        TaskService service = new TaskService(repository, events, properties);
        when(repository.countByCompletedFalse()).thenReturn(1L);

        assertThrows(TooManyOpenTasksException.class,
                () -> service.create("Another task", "Spring", 2));

        verify(repository, never()).save(any());
        verify(events, never()).taskCreated(any(), any());
    }

    @Test
    void missingTaskProducesDomainSpecificFailure() {
        TaskService service = new TaskService(repository, events, new StudyProperties(20, 3));
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> service.complete(99L));
        verify(events, never()).taskCompleted(any());
    }
}
