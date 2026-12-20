package com.university.lab9.model;

import java.util.List;

/**
 * Абзац — последовательность предложений.
 */
public final class Paragraph {

    private final String text;
    private final List<Sentence> sentences;

    public Paragraph(String text, List<Sentence> sentences) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Paragraph text must not be blank.");
        }
        this.text = text;
        this.sentences = List.copyOf(sentences);
    }

    public String getText() {
        return text;
    }

    public List<Sentence> getSentences() {
        return sentences;
    }

    @Override
    public String toString() {
        return text;
    }
}
