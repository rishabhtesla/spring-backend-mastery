package com.rishabh.springmastery.application;

/** Application boundary that keeps TaskService independent of Spring's event API. */
public interface TaskEventPublisher {
    void taskCreated(Long taskId, String title);

    void taskCompleted(Long taskId);
}
