package com.university.lab11.repository;

import com.university.lab11.model.Task;

import java.util.List;
import java.util.Optional;

/**
 * Интерфейс хранилища задач (абстракция над способом хранения данных).
 */
public interface TaskRepository {

    List<Task> findAll();

    Optional<Task> findById(String id);

    void save(Task task);

    void deleteById(String id);
}
