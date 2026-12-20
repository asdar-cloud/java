package com.university.lab8.service;

import java.util.regex.Pattern;

/**
 * Вариант C, задание 1.
 * Проверить, является ли строка сильным паролем.
 * Пароль считается сильным, если:
 *   - его длина больше либо равна 10 символам;
 *   - он содержит как минимум одну цифру, одну букву в верхнем
 *     и одну букву в нижнем регистре;
 *   - пароль может содержать только латинские буквы и/или цифры,
 *     а также символ «_».
 *
 * Задача решена двумя способами: через методы класса String и через
 * возможности интерфейса Stream (метод chars()). В обоих способах
 * обязательно используются регулярные выражения.
 */
public class TaskC1StrongPasswordService {

    /** Допустимые символы и минимальная длина (10 и более). */
    private static final Pattern ALLOWED_CHARS_PATTERN = Pattern.compile("^[A-Za-z0-9_]{10,}$");

    /** Одна цифра. */
    private static final Pattern DIGIT_PATTERN = Pattern.compile(".*\\d.*");

    /** Одна буква в верхнем регистре. */
    private static final Pattern UPPERCASE_PATTERN = Pattern.compile(".*[A-Z].*");

    /** Одна буква в нижнем регистре. */
    private static final Pattern LOWERCASE_PATTERN = Pattern.compile(".*[a-z].*");

    public boolean isStrongWithStringMethods(String password) {
        if (password == null) {
            return false;
        }
        return password.matches(ALLOWED_CHARS_PATTERN.pattern())
                && password.matches(DIGIT_PATTERN.pattern())
                && password.matches(UPPERCASE_PATTERN.pattern())
                && password.matches(LOWERCASE_PATTERN.pattern());
    }

    public boolean isStrongWithStream(String password) {
        if (password == null) {
            return false;
        }
        if (!ALLOWED_CHARS_PATTERN.matcher(password).matches()) {
            return false;
        }

        boolean hasDigit = password.chars().anyMatch(c -> c >= '0' && c <= '9');
        boolean hasUppercase = password.chars().anyMatch(c -> c >= 'A' && c <= 'Z');
        boolean hasLowercase = password.chars().anyMatch(c -> c >= 'a' && c <= 'z');

        return hasDigit && hasUppercase && hasLowercase;
    }
}
