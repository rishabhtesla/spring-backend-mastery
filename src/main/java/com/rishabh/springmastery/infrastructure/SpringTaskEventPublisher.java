package com.rishabh.springmastery.infrastructure;

import com.rishabh.springmastery.application.TaskCompletedEvent;
import com.rishabh.springmastery.application.TaskCreatedEvent;
import com.rishabh.springmastery.application.TaskEventPublisher;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/** Adapter from the application-owned port to Spring's local event mechanism. */
@Component
public class SpringTaskEventPublisher implements TaskEventPublisher {
    private final ApplicationEventPublisher publisher;

    public SpringTaskEventPublisher(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    @Override
    public void taskCreated(Long taskId, String title) {
        publisher.publishEvent(new TaskCreatedEvent(taskId, title));
    }

    @Override
    public void taskCompleted(Long taskId) {
        publisher.publishEvent(new TaskCompletedEvent(taskId));
    }
}
