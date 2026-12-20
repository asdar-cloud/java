package com.university.lab9.service;

import com.university.lab9.model.Sentence;
import com.university.lab9.model.Text;
import com.university.lab9.model.Word;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Задание 1: найти наибольшее количество предложений текста,
 * в которых есть одинаковые слова.
 * <p>
 * Для каждого слова (без учёта регистра) считается, в скольких предложениях
 * оно встречается. Затем находится максимум и все слова, его достигшие.
 */
public class RepeatedWordsService {

    public RepeatedWordsResult findWordsInMostSentences(Text text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null.");
        }

        List<Sentence> sentences = text.getSentences();
        Map<String, Set<Integer>> sentencesByWord = new LinkedHashMap<>();

        for (int sentenceIndex = 0; sentenceIndex < sentences.size(); sentenceIndex++) {
            Set<String> uniqueWordsInSentence = new HashSet<>();
            for (Word word : sentences.get(sentenceIndex).getWords()) {
                uniqueWordsInSentence.add(word.normalized());
            }
            for (String normalized : uniqueWordsInSentence) {
                sentencesByWord
                        .computeIfAbsent(normalized, key -> new LinkedHashSet<>())
                        .add(sentenceIndex);
            }
        }

        int maxSentenceCount = sentencesByWord.values().stream()
                .mapToInt(Set::size)
                .max()
                .orElse(0);

        List<String> words = sentencesByWord.entrySet().stream()
                .filter(entry -> entry.getValue().size() == maxSentenceCount)
                .map(Map.Entry::getKey)
                .sorted()
                .toList();

        return new RepeatedWordsResult(maxSentenceCount, words, sentences.size());
    }

    public String formatResult(RepeatedWordsResult result) {
        StringBuilder builder = new StringBuilder();
        builder.append("Всего предложений в тексте: ").append(result.totalSentences()).append('\n');

        if (!result.hasRepetitions()) {
            builder.append("Повторяющихся слов (встречающихся более чем в одном предложении) не найдено.")
                    .append('\n');
            return builder.toString();
        }

        builder.append("Наибольшее количество предложений с одинаковым словом: ")
                .append(result.maxSentenceCount())
                .append('\n');
        builder.append("Слова, встречающиеся в этом количестве предложений (")
                .append(result.words().size())
                .append("):\n");
        for (String word : result.words()) {
            builder.append("  - ").append(word).append('\n');
        }
        return builder.toString();
    }
}
