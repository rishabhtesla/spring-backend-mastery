package com.rishabh.springmastery.application;

/** Expected lookup failure translated to HTTP 404 by the web adapter. */
public final class TaskNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public TaskNotFoundException(Long id) {
        super("study task not found: " + id);
    }
}
