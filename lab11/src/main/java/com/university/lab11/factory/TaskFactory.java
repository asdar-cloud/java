package com.university.lab11.factory;

import com.university.lab11.model.Priority;
import com.university.lab11.model.RecurrenceUnit;
import com.university.lab11.model.RecurringTask;
import com.university.lab11.model.SimpleTask;
import com.university.lab11.model.Task;
import com.university.lab11.model.TaskStatus;
import com.university.lab11.model.TaskType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Фабрика задач (паттерн GoF «Фабрика»). Единая точка создания объектов
 * иерархии {@link Task} как для новых задач, так и при чтении из файла.
 */
public class TaskFactory {

    private static final Logger logger = LogManager.getLogger(TaskFactory.class);

    public Task createNew(TaskType type,
                          String title,
                          String description,
                          Priority priority,
                          LocalDate deadline,
                          RecurrenceUnit recurrenceUnit,
                          int interval) {
        String id = UUID.randomUUID().toString();
        logger.debug("Creating new task of type {} with id {}", type, id);
        return build(type, id, title, description, priority, TaskStatus.TODO,
                deadline, LocalDateTime.now(), recurrenceUnit, interval);
    }

    public Task fromStoredFields(TaskType type,
                                 String id,
                                 String title,
                                 String description,
                                 Priority priority,
                                 TaskStatus status,
                                 LocalDate deadline,
                                 LocalDateTime createdAt,
                                 RecurrenceUnit recurrenceUnit,
                                 int interval) {
        return build(type, id, title, description, priority, status,
                deadline, createdAt, recurrenceUnit, interval);
    }

    private Task build(TaskType type,
                       String id,
                       String title,
                       String description,
                       Priority priority,
                       TaskStatus status,
                       LocalDate deadline,
                       LocalDateTime createdAt,
                       RecurrenceUnit recurrenceUnit,
                       int interval) {
        if (type == TaskType.RECURRING) {
            return new RecurringTask(id, title, description, priority, status,
                    deadline, createdAt, recurrenceUnit, interval);
        }
        return new SimpleTask(id, title, description, priority, status, deadline, createdAt);
    }
}
