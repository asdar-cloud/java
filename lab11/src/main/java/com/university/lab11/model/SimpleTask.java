package com.university.lab11.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Обычная (одноразовая) задача.
 */
public final class SimpleTask extends Task {

    public SimpleTask(String id,
                      String title,
                      String description,
                      Priority priority,
                      TaskStatus status,
                      LocalDate deadline,
                      LocalDateTime createdAt) {
        super(id, title, description, priority, status, deadline, createdAt);
    }

    @Override
    public String describe() {
        return "Обычная задача: " + getTitle()
                + " [" + getPriority() + ", " + getStatus() + "]";
    }

    @Override
    public TaskType getType() {
        return TaskType.SIMPLE;
    }
}
