package com.university.lab10.exception;

/**
 * Базовое собственное (checked) исключение для ошибок обработки файла чисел.
 */
public class NumbersFileException extends Exception {

    public NumbersFileException(String message) {
        super(message);
    }

    public NumbersFileException(String message, Throwable cause) {
        super(message, cause);
    }
}
