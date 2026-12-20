package com.university.lab11.service.strategy;

import com.university.lab11.model.Task;
import com.university.lab11.service.TaskSortStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Сортировка задач по сроку выполнения (сначала ближайшие; без срока — в конце).
 */
public class DeadlineSortStrategy implements TaskSortStrategy {

    @Override
    public List<Task> sort(List<Task> tasks) {
        List<Task> result = new ArrayList<>(tasks);
        result.sort(Comparator
                .comparing(Task::getDeadline,
                        Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(Task::getTitle, String.CASE_INSENSITIVE_ORDER));
        return result;
    }

    @Override
    public String getName() {
        return "По сроку";
    }

    @Override
    public String toString() {
        return getName();
    }
}
