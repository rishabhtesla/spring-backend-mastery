package com.rishabh.springmastery.application;

/** Immutable local event published after the entity transition occurs. */
public record TaskCompletedEvent(Long taskId) {
}
