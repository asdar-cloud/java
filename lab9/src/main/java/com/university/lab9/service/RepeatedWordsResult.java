package com.university.lab9.service;

import java.util.List;

/**
 * Результат выполнения задания: наибольшее количество предложений,
 * в которых встречается одно и то же слово, и сами эти слова.
 */
public record RepeatedWordsResult(int maxSentenceCount, List<String> words, int totalSentences) {

    public RepeatedWordsResult {
        words = List.copyOf(words);
    }

    public boolean hasRepetitions() {
        return maxSentenceCount > 1;
    }
}
