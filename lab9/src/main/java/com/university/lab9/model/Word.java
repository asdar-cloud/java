package com.university.lab9.model;

import java.util.Locale;

/**
 * Слово — последовательность букв и/или цифр.
 */
public final class Word extends Lexeme {

    public Word(String text) {
        super(text);
    }

    public String getText() {
        return getRepresentation();
    }

    /**
     * Нормализованная форма слова (без учёта регистра) для сравнения.
     */
    public String normalized() {
        return getRepresentation().toLowerCase(Locale.ROOT);
    }

    @Override
    public boolean isWord() {
        return true;
    }
}
