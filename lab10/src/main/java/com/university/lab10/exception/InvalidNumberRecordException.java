package com.university.lab10.exception;

/**
 * Некорректная (отсутствующая или повреждённая) запись в файле.
 */
public class InvalidNumberRecordException extends NumbersFileException {

    public InvalidNumberRecordException(String message) {
        super(message);
    }

    public InvalidNumberRecordException(String message, Throwable cause) {
        super(message, cause);
    }
}
