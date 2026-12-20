package com.university.lab11.view;

import com.university.lab11.model.RecurringTask;
import com.university.lab11.model.Task;

/**
 * Вспомогательные методы форматирования для представления.
 */
final class ViewFormatting {

    private ViewFormatting() {
    }

    static String recurrence(Task task) {
        if (task instanceof RecurringTask recurringTask) {
            return "каждые " + recurringTask.getInterval() + " " + recurringTask.getRecurrenceUnit();
        }
        return "—";
    }
}
