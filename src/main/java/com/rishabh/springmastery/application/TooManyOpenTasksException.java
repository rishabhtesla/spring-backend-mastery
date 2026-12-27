package com.rishabh.springmastery.application;

/** Expected business rejection when configured work-in-progress capacity is full. */
public final class TooManyOpenTasksException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public TooManyOpenTasksException(int maximum) {
        super("maximum open task count reached: " + maximum);
    }
}
