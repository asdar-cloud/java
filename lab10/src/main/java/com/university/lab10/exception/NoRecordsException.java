package com.university.lab10.exception;

/**
 * В файле отсутствуют корректные записи о числах.
 */
public class NoRecordsException extends NumbersFileException {

    public NoRecordsException(String message) {
        super(message);
    }
}
