package com.university.lab11.service;

import com.university.lab11.model.Task;
import com.university.lab11.repository.TaskRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/**
 * Бизнес-логика управления задачами. Не зависит от интерфейса и от
 * конкретного способа хранения данных.
 */
public class TaskService {

    private static final Logger logger = LogManager.getLogger(TaskService.class);

    private final TaskRepository repository;
    private final TaskValidator validator;
    private final List<TaskObserver> observers = new ArrayList<>();

    public TaskService(TaskRepository repository, TaskValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public void addObserver(TaskObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(TaskObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (TaskObserver observer : observers) {
            observer.onTasksChanged();
        }
    }

    public List<Task> getAll() {
        List<Task> tasks = repository.findAll();
        logger.debug("Returning {} task(s).", tasks.size());
        return tasks;
    }

    public Optional<Task> findById(String id) {
        return repository.findById(id);
    }

    public Task create(Task task) {
        validator.validate(task);
        repository.save(task);
        logger.info("Task created: {}", task.describe());
        notifyObservers();
        return task;
    }

    public Task update(Task task) {
        validator.validate(task);
        if (repository.findById(task.getId()).isEmpty()) {
            logger.warn("Attempt to update non-existing task with id {}", task.getId());
            throw new ValidationException("Задача с идентификатором " + task.getId() + " не найдена.");
        }
        repository.save(task);
        logger.info("Task updated: {}", task.describe());
        notifyObservers();
        return task;
    }

    public boolean delete(String id) {
        if (id == null || repository.findById(id).isEmpty()) {
            logger.warn("Attempt to delete non-existing task with id {}", id);
            return false;
        }
        repository.deleteById(id);
        logger.info("Task deleted, id={}", id);
        notifyObservers();
        return true;
    }

    public List<Task> search(String query) {
        if (query == null || query.isBlank()) {
            return getAll();
        }
        String needle = query.toLowerCase(Locale.ROOT).trim();
        List<Task> matches = repository.findAll().stream()
                .filter(task -> contains(task.getTitle(), needle)
                        || contains(task.getDescription(), needle))
                .toList();
        logger.debug("Search '{}' matched {} task(s).", query, matches.size());
        return matches;
    }

    public List<Task> sorted(TaskSortStrategy strategy) {
        return strategy.sort(repository.findAll());
    }

    public TaskStatistics statistics(LocalDate today) {
        return TaskStatistics.of(repository.findAll(), today);
    }

    private boolean contains(String value, String needle) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(needle);
    }
}
