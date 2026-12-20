package com.university.lab9.model;

import java.util.List;

/**
 * Текст — последовательность абзацев.
 */
public final class Text {

    private final List<Paragraph> paragraphs;

    public Text(List<Paragraph> paragraphs) {
        this.paragraphs = List.copyOf(paragraphs);
    }

    public List<Paragraph> getParagraphs() {
        return paragraphs;
    }

    public List<Sentence> getSentences() {
        return paragraphs.stream()
                .flatMap(paragraph -> paragraph.getSentences().stream())
                .toList();
    }

    public List<Word> getWords() {
        return paragraphs.stream()
                .flatMap(paragraph -> paragraph.getSentences().stream())
                .flatMap(sentence -> sentence.getWords().stream())
                .toList();
    }

    public int sentenceCount() {
        return paragraphs.stream().mapToInt(paragraph -> paragraph.getSentences().size()).sum();
    }

    public int paragraphCount() {
        return paragraphs.size();
    }
}
