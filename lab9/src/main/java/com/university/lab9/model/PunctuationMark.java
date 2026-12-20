package com.university.lab9.model;

/**
 * Знак препинания.
 */
public final class PunctuationMark extends Lexeme {

    public PunctuationMark(String mark) {
        super(mark);
    }

    public String getMark() {
        return getRepresentation();
    }

    @Override
    public boolean isWord() {
        return false;
    }
}
