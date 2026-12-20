package com.university.lab11.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Абстрактная задача — базовый класс иерархии сущностей.
 * Содержит общие поля и поведение; конкретные типы задач
 * (обычная, повторяющаяся) реализуют абстрактные методы.
 */
public abstract class Task implements Identifiable {

    private final String id;
    private String title;
    private String description;
    private Priority priority;
    private TaskStatus status;
    private LocalDate deadline;
    private final LocalDateTime createdAt;

    protected Task(String id,
                   String title,
                   String description,
                   Priority priority,
                   TaskStatus status,
                   LocalDate deadline,
                   LocalDateTime createdAt) {
        this.id = Objects.requireNonNull(id, "id");
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.deadline = deadline;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    @Override
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isOverdue(LocalDate today) {
        return deadline != null && !status.isFinished() && deadline.isBefore(today);
    }

    /** Полиморфное текстовое описание задачи. */
    public abstract String describe();

    /** Тип задачи (для сериализации и фабрики). */
    public abstract TaskType getType();

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Task task = (Task) other;
        return id.equals(task.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return describe();
    }
}
