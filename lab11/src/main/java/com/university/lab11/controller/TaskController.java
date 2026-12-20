package com.university.lab11.controller;

import com.university.lab11.factory.TaskFactory;
import com.university.lab11.model.Priority;
import com.university.lab11.model.RecurrenceUnit;
import com.university.lab11.model.Task;
import com.university.lab11.model.TaskStatus;
import com.university.lab11.model.TaskType;
import com.university.lab11.service.TaskObserver;
import com.university.lab11.service.TaskService;
import com.university.lab11.service.TaskSortStrategy;
import com.university.lab11.service.TaskStatistics;
import com.university.lab11.service.ValidationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.List;

/**
 * Контроллер (слой MVC): связывает представление и бизнес-логику.
 * Ловит исключения и возвращает результат, пригодный для показа в UI.
 */
public class TaskController {

    private static final Logger logger = LogManager.getLogger(TaskController.class);

    private final TaskService service;
    private final TaskFactory factory;

    public TaskController(TaskService service, TaskFactory factory) {
        this.service = service;
        this.factory = factory;
    }

    public void addObserver(TaskObserver observer) {
        service.addObserver(observer);
    }

    public List<Task> getAll() {
        try {
            return service.getAll();
        } catch (RuntimeException exception) {
            logger.error("Failed to load tasks", exception);
            return List.of();
        }
    }

    public List<Task> search(String query) {
        try {
            return service.search(query);
        } catch (RuntimeException exception) {
            logger.error("Search failed", exception);
            return List.of();
        }
    }

    public List<Task> sorted(TaskSortStrategy strategy) {
        try {
            return service.sorted(strategy);
        } catch (RuntimeException exception) {
            logger.error("Sorting failed", exception);
            return List.of();
        }
    }

    public List<Task> searchSorted(String query, TaskSortStrategy strategy) {
        try {
            return strategy.sort(service.search(query));
        } catch (RuntimeException exception) {
            logger.error("Search/sort failed", exception);
            return List.of();
        }
    }

    public OperationResult createTask(TaskType type,
                                      String title,
                                      String description,
                                      Priority priority,
                                      LocalDate deadline,
                                      RecurrenceUnit recurrenceUnit,
                                      int interval) {
        try {
            Task task = factory.createNew(type, title, description, priority, deadline, recurrenceUnit, interval);
            service.create(task);
            return OperationResult.ok("Задача успешно создана.");
        } catch (ValidationException exception) {
            logger.warn("Task creation rejected: {}", exception.getMessage());
            return OperationResult.fail(exception.getMessage());
        } catch (RuntimeException exception) {
            logger.error("Failed to create task", exception);
            return OperationResult.fail("Не удалось создать задачу. Обратитесь к администратору.");
        }
    }

    public OperationResult updateTask(Task task,
                                      String title,
                                      String description,
                                      Priority priority,
                                      TaskStatus status,
                                      LocalDate deadline) {
        try {
            task.setTitle(title);
            task.setDescription(description);
            task.setPriority(priority);
            task.setStatus(status);
            task.setDeadline(deadline);
            service.update(task);
            return OperationResult.ok("Задача успешно обновлена.");
        } catch (ValidationException exception) {
            logger.warn("Task update rejected: {}", exception.getMessage());
            return OperationResult.fail(exception.getMessage());
        } catch (RuntimeException exception) {
            logger.error("Failed to update task", exception);
            return OperationResult.fail("Не удалось обновить задачу. Обратитесь к администратору.");
        }
    }

    public OperationResult deleteTask(String id) {
        try {
            boolean deleted = service.delete(id);
            return deleted
                    ? OperationResult.ok("Задача удалена.")
                    : OperationResult.fail("Задача не найдена.");
        } catch (RuntimeException exception) {
            logger.error("Failed to delete task", exception);
            return OperationResult.fail("Не удалось удалить задачу. Обратитесь к администратору.");
        }
    }

    public TaskStatistics statistics() {
        return service.statistics(LocalDate.now());
    }
}
