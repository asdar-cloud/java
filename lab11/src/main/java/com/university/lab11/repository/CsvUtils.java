package com.university.lab11.repository;

import java.util.ArrayList;
import java.util.List;

/**
 * Вспомогательные методы для чтения и записи данных в формате CSV.
 * Корректно обрабатывает кавычки и переводы строк внутри полей.
 */
final class CsvUtils {

    private CsvUtils() {
    }

    static String toLine(List<String> values) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                builder.append(',');
            }
            builder.append(escape(values.get(i)));
        }
        return builder.toString();
    }

    /**
     * Разбирает всё содержимое файла на записи (списки полей).
     * Поля в кавычках могут содержать запятые и переводы строк.
     */
    static List<List<String>> parse(String content) {
        List<List<String>> records = new ArrayList<>();
        List<String> record = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;
        int index = 0;

        while (index < content.length()) {
            char character = content.charAt(index);
            if (inQuotes) {
                if (character == '"') {
                    if (index + 1 < content.length() && content.charAt(index + 1) == '"') {
                        field.append('"');
                        index += 2;
                    } else {
                        inQuotes = false;
                        index++;
                    }
                } else {
                    field.append(character);
                    index++;
                }
            } else if (character == '"') {
                inQuotes = true;
                index++;
            } else if (character == ',') {
                record.add(field.toString());
                field.setLength(0);
                index++;
            } else if (character == '\n') {
                record.add(field.toString());
                field.setLength(0);
                records.add(record);
                record = new ArrayList<>();
                index++;
            } else if (character == '\r') {
                index++;
            } else {
                field.append(character);
                index++;
            }
        }

        if (field.length() > 0 || !record.isEmpty()) {
            record.add(field.toString());
            records.add(record);
        }
        return records;
    }

    private static String escape(String value) {
        String safe = value == null ? "" : value;
        if (safe.contains(",") || safe.contains("\"")
                || safe.contains("\n") || safe.contains("\r")) {
            return "\"" + safe.replace("\"", "\"\"") + "\"";
        }
        return safe;
    }
}
