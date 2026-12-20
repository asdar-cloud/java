package com.university.lab8.service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Вариант A, задание 1.
 * В каждом слове текста k-ю букву заменить заданным символом.
 * Если k больше длины слова, корректировку не выполнять.
 *
 * Задача решена двумя способами: через методы класса String (StringBuilder)
 * и через возможности интерфейса Stream. В обоих способах используются
 * регулярные выражения для поиска слов.
 */
public class TaskA1KthLetterReplacementService {

    /** Шаблон для поиска слов. */
    private static final Pattern WORD_PATTERN = Pattern.compile("\\p{L}+");

    public String replaceKthLetterWithStringMethods(String text, int k, char replacement) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null.");
        }

        Matcher matcher = WORD_PATTERN.matcher(text);
        StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            String updatedWord = replaceInWord(matcher.group(), k, replacement);
            matcher.appendReplacement(result, Matcher.quoteReplacement(updatedWord));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    public String replaceKthLetterWithStream(String text, int k, char replacement) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null.");
        }

        List<String> segments = splitIntoSegments(text);

        // Сегменты чередуются: разделитель, слово, разделитель, слово, ..., разделитель.
        // Слова стоят на нечётных позициях — их и преобразуем.
        return IntStream.range(0, segments.size())
                .mapToObj(index -> index % 2 == 1
                        ? replaceInWord(segments.get(index), k, replacement)
                        : segments.get(index))
                .collect(Collectors.joining());
    }

    private List<String> splitIntoSegments(String text) {
        List<String> segments = new ArrayList<>();
        Matcher matcher = WORD_PATTERN.matcher(text);
        int lastEnd = 0;
        while (matcher.find()) {
            segments.add(text.substring(lastEnd, matcher.start()));
            segments.add(matcher.group());
            lastEnd = matcher.end();
        }
        segments.add(text.substring(lastEnd));
        return segments;
    }

    private String replaceInWord(String word, int k, char replacement) {
        if (k < 1 || k > word.length()) {
            return word;
        }
        return word.substring(0, k - 1) + replacement + word.substring(k);
    }
}
