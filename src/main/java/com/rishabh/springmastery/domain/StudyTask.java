package com.rishabh.springmastery.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

/**
 * JPA entity that owns task state transitions. Setters are intentionally absent
 * so callers cannot bypass validation by changing persistence fields directly.
 */
@Entity
@Table(name = "study_task")
public class StudyTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(nullable = false, length = 60)
    private String topic;

    @Column(nullable = false)
    private int priority;

    @Column(nullable = false)
    private boolean completed;

    @Version
    private long version;

    protected StudyTask() {
        // JPA constructs entities reflectively. Application code uses create().
    }

    private StudyTask(String title, String topic, int priority) {
        this.title = requireText(title, "title");
        this.topic = requireText(topic, "topic");
        if (priority < 1 || priority > 5) {
            throw new IllegalArgumentException("priority must be between 1 and 5");
        }
        this.priority = priority;
    }

    public static StudyTask create(String title, String topic, int priority) {
        return new StudyTask(title, topic, priority);
    }

    /** Idempotent completion means duplicate client requests do not undo state. */
    public void complete() {
        completed = true;
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return value.trim();
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getTopic() { return topic; }
    public int getPriority() { return priority; }
    public boolean isCompleted() { return completed; }
    public long getVersion() { return version; }
}
