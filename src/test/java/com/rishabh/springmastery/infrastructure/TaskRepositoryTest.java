package com.rishabh.springmastery.infrastructure;

import com.rishabh.springmastery.SpringBackendMasteryApplication;
import com.rishabh.springmastery.domain.StudyTask;
import com.rishabh.springmastery.domain.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = SpringBackendMasteryApplication.class)
@Transactional
class TaskRepositoryTest {
    @Autowired TaskRepository repository;

    @BeforeEach
    void clearDatabase() {
        repository.deleteAll();
    }

    @Test
    void derivedQueryOrdersOpenHighPriorityTasksBeforeCompletedTasks() {
        StudyTask low = repository.save(StudyTask.create("Low", "Java", 1));
        StudyTask high = repository.save(StudyTask.create("High", "Spring", 5));
        StudyTask completed = repository.save(StudyTask.create("Done", "SQL", 5));
        completed.complete();
        repository.flush();

        List<StudyTask> ordered = repository.findAllByOrderByCompletedAscPriorityDescIdAsc();

        assertEquals(List.of(high.getId(), low.getId(), completed.getId()),
                ordered.stream().map(StudyTask::getId).toList());
        assertEquals(2L, repository.countByCompletedFalse());
    }
}
