package com.rishabh.springmastery.web;

import com.rishabh.springmastery.domain.StudyTask;

/** HTTP output contract deliberately separated from the persistence entity. */
public record TaskResponse(Long id, String title, String topic, int priority, boolean completed) {
    /** Converts a managed entity to a stable transport value. */
    public static TaskResponse from(StudyTask task) {
        return new TaskResponse(
                task.getId(), task.getTitle(), task.getTopic(), task.getPriority(), task.isCompleted());
    }
}
