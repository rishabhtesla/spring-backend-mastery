package com.rishabh.springmastery.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Spring Data creates the implementation from this interface at application startup. */
public interface TaskRepository extends JpaRepository<StudyTask, Long> {
    /** Counts active work for the application capacity invariant. */
    long countByCompletedFalse();

    /** Method-name parsing produces an ordered query without handwritten SQL. */
    List<StudyTask> findAllByOrderByCompletedAscPriorityDescIdAsc();
}
