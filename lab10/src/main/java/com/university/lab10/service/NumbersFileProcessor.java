package com.university.lab10.service;

import com.university.lab10.exception.InsufficientMemoryException;
import com.university.lab10.exception.InvalidNumberRecordException;
import com.university.lab10.exception.NoRecordsException;
import com.university.lab10.exception.NumbersFileException;
import com.university.lab10.exception.ValueOutOfRangeException;
import com.university.lab10.model.NumberRecord;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Чтение и обработка файла с числами, у каждого из которых указана своя локаль.
 * Формат записи: "<значение>;<языковая метка локали>", например "1.234,56;de-DE".
 */
public class NumbersFileProcessor {

    /** Максимально допустимое по модулю значение числа. */
    public static final double MAX_ABSOLUTE_VALUE = 1.0E12;

    private static final Pattern RECORD_PATTERN =
            Pattern.compile("^\\s*([^;]+?)\\s*;\\s*([A-Za-z]{2,3}(?:[-_][A-Za-z0-9]+)*)\\s*$");

    public List<NumberRecord> readRecords(Path path) throws NumbersFileException, IOException {
        if (path == null) {
            throw new IllegalArgumentException("Path must not be null.");
        }
        if (!Files.exists(path)) {
            throw new FileNotFoundException("Файл не найден по адресу: " + path.toAbsolutePath());
        }

        List<NumberRecord> records = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                records.add(parseRecord(line, lineNumber));
            }
        } catch (OutOfMemoryError error) {
            throw new InsufficientMemoryException("Недостаточно памяти при чтении файла: " + path, error);
        }

        if (records.isEmpty()) {
            throw new NoRecordsException("Файл не содержит ни одной корректной записи о числе: " + path);
        }
        return records;
    }

    public NumberRecord parseRecord(String line, int lineNumber) throws NumbersFileException {
        Matcher matcher = RECORD_PATTERN.matcher(line);
        if (!matcher.matches()) {
            throw new InvalidNumberRecordException(
                    "Некорректная запись в строке " + lineNumber + ": '" + line + "'");
        }

        String rawValue = matcher.group(1).trim();
        String localeTag = matcher.group(2);
        Locale locale = Locale.forLanguageTag(localeTag);
        if (locale.getLanguage().isEmpty()) {
            throw new InvalidNumberRecordException(
                    "Недопустимая локаль '" + localeTag + "' в строке " + lineNumber + ".");
        }

        double value = parseValue(rawValue, locale, lineNumber);
        return new NumberRecord(rawValue, locale, value);
    }

    private double parseValue(String rawValue, Locale locale, int lineNumber) throws NumbersFileException {
        NumberFormat format = NumberFormat.getInstance(locale);
        ParsePosition position = new ParsePosition(0);
        Number parsed = format.parse(rawValue, position);

        if (parsed == null || position.getIndex() != rawValue.length()) {
            throw new InvalidNumberRecordException(
                    "Значение '" + rawValue + "' не является числом для локали "
                            + locale.toLanguageTag() + " (строка " + lineNumber + ").");
        }

        double value = parsed.doubleValue();
        if (Double.isNaN(value) || Double.isInfinite(value) || Math.abs(value) > MAX_ABSOLUTE_VALUE) {
            throw new ValueOutOfRangeException(
                    "Значение '" + rawValue + "' в строке " + lineNumber
                            + " выходит за пределы допустимого диапазона (|x| <= " + MAX_ABSOLUTE_VALUE + ").");
        }
        return value;
    }

    public double sum(List<NumberRecord> records) {
        return records.stream().mapToDouble(NumberRecord::value).sum();
    }

    public double average(List<NumberRecord> records) throws NoRecordsException {
        if (records == null || records.isEmpty()) {
            throw new NoRecordsException("Невозможно вычислить среднее: список чисел пуст.");
        }
        return sum(records) / records.size();
    }
}
