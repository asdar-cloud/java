package com.university.lab11.model;

/**
 * Единица повторения для повторяющихся задач.
 */
public enum RecurrenceUnit {
    DAY("день"),
    WEEK("неделя"),
    MONTH("месяц");

    private final String title;

    RecurrenceUnit(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title;
    }
}
