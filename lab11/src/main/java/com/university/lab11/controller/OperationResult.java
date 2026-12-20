package com.university.lab11.controller;

/**
 * Результат операции, безопасный для отображения в интерфейсе
 * (без стектрейсов).
 */
public record OperationResult(boolean success, String message) {

    public static OperationResult ok(String message) {
        return new OperationResult(true, message);
    }

    public static OperationResult fail(String message) {
        return new OperationResult(false, message);
    }
}
