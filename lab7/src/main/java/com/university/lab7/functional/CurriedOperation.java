package com.university.lab7.functional;

@FunctionalInterface
public interface CurriedOperation<T, U, R> {
    UnaryStep<U, R> applyFirst(T firstArg);

    @FunctionalInterface
    interface UnaryStep<U, R> {
        R applySecond(U secondArg);
    }
}
