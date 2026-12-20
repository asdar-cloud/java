package com.university.lab9.model;

import java.util.List;

/**
 * Предложение — последовательность лексем (слов и знаков препинания).
 */
public final class Sentence {

    private final String text;
    private final List<Lexeme> lexemes;

    public Sentence(String text, List<Lexeme> lexemes) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Sentence text must not be blank.");
        }
        this.text = text;
        this.lexemes = List.copyOf(lexemes);
    }

    public String getText() {
        return text;
    }

    public List<Lexeme> getLexemes() {
        return lexemes;
    }

    public List<Word> getWords() {
        return lexemes.stream()
                .filter(Lexeme::isWord)
                .map(Word.class::cast)
                .toList();
    }

    @Override
    public String toString() {
        return text;
    }
}
