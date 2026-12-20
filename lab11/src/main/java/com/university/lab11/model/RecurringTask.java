package com.university.lab11.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Повторяющаяся задача с указанием периодичности.
 */
public final class RecurringTask extends Task {

    private final RecurrenceUnit recurrenceUnit;
    private final int interval;

    public RecurringTask(String id,
                         String title,
                         String description,
                         Priority priority,
                         TaskStatus status,
                         LocalDate deadline,
                         LocalDateTime createdAt,
                         RecurrenceUnit recurrenceUnit,
                         int interval) {
        super(id, title, description, priority, status, deadline, createdAt);
        this.recurrenceUnit = recurrenceUnit;
        this.interval = interval;
    }

    public RecurrenceUnit getRecurrenceUnit() {
        return recurrenceUnit;
    }

    public int getInterval() {
        return interval;
    }

    @Override
    public String describe() {
        return "Повторяющаяся задача: " + getTitle()
                + " (каждые " + interval + " " + recurrenceUnit + ")";
    }

    @Override
    public TaskType getType() {
        return TaskType.RECURRING;
    }
}
