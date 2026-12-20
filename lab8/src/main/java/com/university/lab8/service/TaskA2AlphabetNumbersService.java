package com.university.lab8.service;

import java.util.Locale;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Вариант A, задание 2.
 * В тексте каждую букву заменить её порядковым номером в алфавите.
 * При выводе: в одной строке печатать текст с двумя пробелами между буквами,
 * в следующей строке внизу под каждой буквой печатать её номер.
 *
 * Поддерживаются русский (33 буквы) и латинский (26 букв) алфавиты,
 * регистр букв не важен.
 *
 * Задача решена двумя способами: через методы класса String и через
 * возможности интерфейса Stream. В обоих способах используются
 * регулярные выражения для распознавания букв.
 */
public class TaskA2AlphabetNumbersService {

    private static final String CYRILLIC = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
    private static final String LATIN = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private static final Pattern LETTER_PATTERN = Pattern.compile("\\p{L}");

    public String encodeWithStringMethods(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null.");
        }

        StringBuilder letterLine = new StringBuilder();
        StringBuilder numberLine = new StringBuilder();
        boolean first = true;

        for (int i = 0; i < text.length(); i++) {
            String letter = text.substring(i, i + 1);
            if (!LETTER_PATTERN.matcher(letter).matches()) {
                continue;
            }

            String number = String.valueOf(alphabetPosition(letter));
            int width = Math.max(1, number.length());

            if (!first) {
                letterLine.append("  ");
                numberLine.append("  ");
            }
            letterLine.append(center(letter, width));
            numberLine.append(center(number, width));
            first = false;
        }

        return letterLine + System.lineSeparator() + numberLine;
    }

    public String encodeWithStream(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null.");
        }

        var letters = text.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .filter(letter -> LETTER_PATTERN.matcher(letter).matches())
                .collect(Collectors.toList());

        var numbers = letters.stream()
                .map(letter -> String.valueOf(alphabetPosition(letter)))
                .collect(Collectors.toList());

        String letterLine = IntStream.range(0, letters.size())
                .mapToObj(i -> center(letters.get(i), Math.max(1, numbers.get(i).length())))
                .collect(Collectors.joining("  "));

        String numberLine = IntStream.range(0, numbers.size())
                .mapToObj(i -> center(numbers.get(i), Math.max(1, numbers.get(i).length())))
                .collect(Collectors.joining("  "));

        return letterLine + System.lineSeparator() + numberLine;
    }

    public int alphabetPosition(String letter) {
        String upper = letter.toUpperCase(Locale.ROOT);

        int cyrillicIndex = CYRILLIC.indexOf(upper);
        if (cyrillicIndex >= 0) {
            return cyrillicIndex + 1;
        }

        int latinIndex = LATIN.indexOf(upper);
        if (latinIndex >= 0) {
            return latinIndex + 1;
        }

        return 0;
    }

    private static String center(String value, int width) {
        if (value.length() >= width) {
            return value;
        }
        // Лишний пробел при нечётном отступе добавляем слева, чтобы не было хвостовых пробелов.
        int totalPadding = width - value.length();
        int rightPadding = totalPadding / 2;
        int leftPadding = totalPadding - rightPadding;
        return " ".repeat(leftPadding) + value + " ".repeat(rightPadding);
    }
}
