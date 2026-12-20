package com.university.lab11.service;

import com.university.lab11.model.Task;

import java.util.List;

/**
 * Стратегия сортировки задач (паттерн GoF «Стратегия»).
 */
public interface TaskSortStrategy {

    List<Task> sort(List<Task> tasks);

    String getName();
}
