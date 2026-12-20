package com.university.lab10.exception;

/**
 * Недостаточно памяти для обработки файла.
 */
public class InsufficientMemoryException extends NumbersFileException {

    public InsufficientMemoryException(String message, Throwable cause) {
        super(message, cause);
    }
}
