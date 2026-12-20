package com.university.lab10.exception;

/**
 * Значение числа выходит за пределы максимально допустимых значений.
 */
public class ValueOutOfRangeException extends NumbersFileException {

    public ValueOutOfRangeException(String message) {
        super(message);
    }
}
