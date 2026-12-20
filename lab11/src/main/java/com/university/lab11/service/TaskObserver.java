package com.university.lab11.service;

/**
 * Наблюдатель за изменениями списка задач (паттерн GoF «Наблюдатель»).
 */
public interface TaskObserver {

    void onTasksChanged();
}
