package com.university.lab11.model;

/**
 * Статус задачи.
 */
public enum TaskStatus {
    TODO("К выполнению"),
    IN_PROGRESS("В работе"),
    DONE("Выполнена"),
    CANCELLED("Отменена");

    private final String title;

    TaskStatus(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public boolean isFinished() {
        return this == DONE || this == CANCELLED;
    }

    @Override
    public String toString() {
        return title;
    }
}
