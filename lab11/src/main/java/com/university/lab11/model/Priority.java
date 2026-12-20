package com.university.lab11.model;

/**
 * Приоритет задачи.
 */
public enum Priority {
    LOW(1, "Низкий"),
    MEDIUM(2, "Средний"),
    HIGH(3, "Высокий"),
    CRITICAL(4, "Критический");

    private final int weight;
    private final String title;

    Priority(int weight, String title) {
        this.weight = weight;
        this.title = title;
    }

    public int getWeight() {
        return weight;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title;
    }
}
