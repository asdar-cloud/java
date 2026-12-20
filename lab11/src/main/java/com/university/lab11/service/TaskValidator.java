package com.university.lab11.service;

import com.university.lab11.model.RecurringTask;
import com.university.lab11.model.Task;

/**
 * Валидация задач. Вся проверка бизнес-правил сосредоточена здесь,
 * а не в классах интерфейса.
 */
public class TaskValidator {

    public static final int MAX_TITLE_LENGTH = 200;
    public static final int MAX_DESCRIPTION_LENGTH = 2000;

    public void validate(Task task) {
        if (task == null) {
            throw new ValidationException("Задача отсутствует.");
        }
        if (isBlank(task.getTitle())) {
            throw new ValidationException("Название задачи не может быть пустым.");
        }
        if (task.getTitle().length() > MAX_TITLE_LENGTH) {
            throw new ValidationException(
                    "Название задачи слишком длинное (максимум " + MAX_TITLE_LENGTH + " символов).");
        }
        if (task.getDescription() != null && task.getDescription().length() > MAX_DESCRIPTION_LENGTH) {
            throw new ValidationException(
                    "Описание задачи слишком длинное (максимум " + MAX_DESCRIPTION_LENGTH + " символов).");
        }
        if (task.getPriority() == null) {
            throw new ValidationException("Не указан приоритет задачи.");
        }
        if (task.getStatus() == null) {
            throw new ValidationException("Не указан статус задачи.");
        }
        if (task instanceof RecurringTask recurringTask) {
            if (recurringTask.getRecurrenceUnit() == null) {
                throw new ValidationException("Не указана единица повторения задачи.");
            }
            if (recurringTask.getInterval() < 1) {
                throw new ValidationException("Интервал повторения должен быть не меньше 1.");
            }
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
