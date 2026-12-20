package com.university.lab11.model;

/**
 * Тип задачи — используется фабрикой и при сериализации.
 */
public enum TaskType {
    SIMPLE("Обычная"),
    RECURRING("Повторяющаяся");

    private final String title;

    TaskType(String title) {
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
