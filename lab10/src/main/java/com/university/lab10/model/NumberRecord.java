package com.university.lab10.model;

import java.util.Locale;

/**
 * Одна прочитанная запись файла: исходное текстовое значение, локаль и число.
 */
public record NumberRecord(String rawValue, Locale locale, double value) {

    @Override
    public String toString() {
        return String.format("'%s' [%s] -> %s", rawValue, locale.toLanguageTag(), value);
    }
}
