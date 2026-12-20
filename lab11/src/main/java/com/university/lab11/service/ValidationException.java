package com.university.lab11.service;

/**
 * Собственное исключение бизнес-логики, возникающее при нарушении
 * правил валидации задачи.
 */
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}
