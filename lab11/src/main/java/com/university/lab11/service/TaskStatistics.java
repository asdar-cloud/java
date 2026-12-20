package com.university.lab11.service;

import com.university.lab11.model.Priority;
import com.university.lab11.model.Task;
import com.university.lab11.model.TaskStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Статистика по задачам.
 */
public record TaskStatistics(int total,
                             Map<TaskStatus, Long> byStatus,
                             Map<Priority, Long> byPriority,
                             long overdue,
                             LocalDate asOf) {

    public String format() {
        StringBuilder builder = new StringBuilder();
        builder.append("Всего задач: ").append(total).append('\n');
        builder.append("Просроченных: ").append(overdue).append(" (на ").append(asOf).append(")\n");
        builder.append("По статусам:\n");
        for (TaskStatus status : TaskStatus.values()) {
            builder.append("  ").append(status.getTitle()).append(": ")
                    .append(byStatus.getOrDefault(status, 0L)).append('\n');
        }
        builder.append("По приоритетам:\n");
        for (Priority priority : Priority.values()) {
            builder.append("  ").append(priority.getTitle()).append(": ")
                    .append(byPriority.getOrDefault(priority, 0L)).append('\n');
        }
        return builder.toString();
    }

    public static TaskStatistics of(List<Task> tasks, LocalDate today) {
        Map<TaskStatus, Long> byStatus = tasks.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        Task::getStatus, java.util.stream.Collectors.counting()));
        Map<Priority, Long> byPriority = tasks.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        Task::getPriority, java.util.stream.Collectors.counting()));
        long overdue = tasks.stream().filter(task -> task.isOverdue(today)).count();
        return new TaskStatistics(tasks.size(), Map.copyOf(byStatus), Map.copyOf(byPriority), overdue, today);
    }
}
