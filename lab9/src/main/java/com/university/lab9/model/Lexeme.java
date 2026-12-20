package com.university.lab9.model;

import java.util.Objects;

/**
 * Лексема — минимальная значимая единица текста.
 * Может быть словом или знаком препинания.
 */
public abstract class Lexeme {

    private final String representation;

    protected Lexeme(String representation) {
        if (representation == null || representation.isBlank()) {
            throw new IllegalArgumentException("Representation of a lexeme must not be blank.");
        }
        this.representation = representation;
    }

    public String getRepresentation() {
        return representation;
    }

    /** Является ли лексема словом. */
    public abstract boolean isWord();

    @Override
    public String toString() {
        return representation;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Lexeme lexeme = (Lexeme) other;
        return representation.equals(lexeme.representation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), representation);
    }
}
