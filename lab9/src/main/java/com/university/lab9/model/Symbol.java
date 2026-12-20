package com.university.lab9.model;

import java.util.regex.Pattern;

/**
 * Символ текста с указанием его категории.
 */
public record Symbol(char value, Category category) {

    public enum Category {
        LETTER, DIGIT, WHITESPACE, PUNCTUATION, OTHER
    }

    private static final Pattern PUNCTUATION_PATTERN = Pattern.compile("\\p{P}");

    public static Symbol of(char value) {
        if (Character.isLetter(value)) {
            return new Symbol(value, Category.LETTER);
        }
        if (Character.isDigit(value)) {
            return new Symbol(value, Category.DIGIT);
        }
        if (Character.isWhitespace(value)) {
            return new Symbol(value, Category.WHITESPACE);
        }
        if (PUNCTUATION_PATTERN.matcher(String.valueOf(value)).matches()) {
            return new Symbol(value, Category.PUNCTUATION);
        }
        return new Symbol(value, Category.OTHER);
    }

    public boolean isLetter() {
        return category == Category.LETTER;
    }

    public boolean isDigit() {
        return category == Category.DIGIT;
    }

    public boolean isWhitespace() {
        return category == Category.WHITESPACE;
    }

    public boolean isPunctuation() {
        return category == Category.PUNCTUATION;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
