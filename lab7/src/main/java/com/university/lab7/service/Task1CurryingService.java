package com.university.lab7.service;

import com.university.lab7.functional.CurriedOperation;

import java.util.function.DoubleFunction;
import java.util.function.DoubleUnaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;

public class Task1CurryingService {

    public CurriedOperation<Double, Double, Double> customCurriedAdder() {
        return a -> b -> a + b;
    }

    public DoubleFunction<DoubleUnaryOperator> standardCurriedAdder() {
        return a -> b -> a + b;
    }

    public CurriedOperation<String, String, Boolean> customCurriedRegexMatcher() {
        return regex -> text -> {
            if (regex == null || text == null) {
                return false;
            }
            return Pattern.matches(regex, text);
        };
    }

    public Function<String, Predicate<String>> standardCurriedRegexMatcher() {
        return regex -> text -> {
            if (regex == null || text == null) {
                return false;
            }
            return Pattern.matches(regex, text);
        };
    }

    public CurriedOperation<String, String, String[]> customCurriedRegexSplitter() {
        return regex -> text -> {
            if (text == null) {
                return new String[0];
            }
            if (regex == null) {
                return new String[]{text};
            }
            return text.split(regex);
        };
    }

    public Function<String, Function<String, String[]>> standardCurriedRegexSplitter() {
        return regex -> text -> {
            if (text == null) {
                return new String[0];
            }
            if (regex == null) {
                return new String[]{text};
            }
            return text.split(regex);
        };
    }
}
