package com.rishabh.springmastery.application;

/** Immutable local event published after a task has been persisted. */
public record TaskCreatedEvent(Long taskId, String title) {
}
