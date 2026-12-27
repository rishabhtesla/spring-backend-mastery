package com.rishabh.springmastery.infrastructure;

import com.rishabh.springmastery.application.TaskCompletedEvent;
import com.rishabh.springmastery.application.TaskCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/** Observable local listener kept separate from task business logic. */
@Component
public class TaskEventLogListener {
    private static final Logger LOGGER = LoggerFactory.getLogger(TaskEventLogListener.class);

    @EventListener
    public void onCreated(TaskCreatedEvent event) {
        LOGGER.info("study task created taskId={} title={}", event.taskId(), event.title());
    }

    @EventListener
    public void onCompleted(TaskCompletedEvent event) {
        LOGGER.info("study task completed taskId={}", event.taskId());
    }
}
