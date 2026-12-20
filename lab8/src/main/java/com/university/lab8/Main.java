// Вариант A
// 1. В каждом слове текста k-ю букву заменить заданным символом. Если k больше длины слова,
//    корректировку не выполнять.
// 2. В тексте каждую букву заменить её порядковым номером в алфавите. При выводе в одной строке
//    печатать текст с двумя пробелами между буквами, в следующей строке внизу под каждой буквой
//    печатать её номер.
//
// Вариант C
// 1. Проверить, является ли строка сильным паролем. Пароль считается сильным, если его длина
//    больше либо равна 10 символам, он содержит как минимум одну цифру, одну букву в верхнем и
//    одну букву в нижнем регистре. Пароль может содержать только латинские буквы и/или цифры,
//    а также символ «_».

package com.university.lab8;

import com.university.lab8.service.TaskA1KthLetterReplacementService;
import com.university.lab8.service.TaskA2AlphabetNumbersService;
import com.university.lab8.service.TaskC1StrongPasswordService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== Lab 8 Started ===");

        runTaskA1();
        runTaskA2();
        runTaskC1();

        logger.info("=== Lab 8 Finished ===");
    }

    private static void runTaskA1() {
        logger.info("--- Task A1: Replace k-th letter in each word ---");
        TaskA1KthLetterReplacementService taskA1 = new TaskA1KthLetterReplacementService();

        String text = "Java makes programming fun and useful";
        int k = 3;
        char symbol = '*';

        logger.info("Text: '{}'", text);
        logger.info("k = {}, replacement symbol = '{}'", k, symbol);
        logger.info("String methods result: '{}'", taskA1.replaceKthLetterWithStringMethods(text, k, symbol));
        logger.info("Stream result:         '{}'", taskA1.replaceKthLetterWithStream(text, k, symbol));

        int tooBigK = 20;
        logger.info("k = {} (greater than every word length) -> unchanged:", tooBigK);
        logger.info("String methods result: '{}'", taskA1.replaceKthLetterWithStringMethods(text, tooBigK, symbol));
        logger.info("Stream result:         '{}'", taskA1.replaceKthLetterWithStream(text, tooBigK, symbol));
    }

    private static void runTaskA2() {
        logger.info("--- Task A2: Replace every letter with its alphabet number ---");
        TaskA2AlphabetNumbersService taskA2 = new TaskA2AlphabetNumbersService();

        String latinText = "Hello";
        logger.info("Latin text: '{}'", latinText);
        logger.info("String methods result:\n{}", taskA2.encodeWithStringMethods(latinText));
        logger.info("Stream result:\n{}", taskA2.encodeWithStream(latinText));

        String cyrillicText = "Привет";
        logger.info("Cyrillic text: '{}'", cyrillicText);
        logger.info("String methods result:\n{}", taskA2.encodeWithStringMethods(cyrillicText));
        logger.info("Stream result:\n{}", taskA2.encodeWithStream(cyrillicText));
    }

    private static void runTaskC1() {
        logger.info("--- Task C1: Strong password check ---");
        TaskC1StrongPasswordService taskC1 = new TaskC1StrongPasswordService();

        String[] passwords = {
                "StrongPass_1",
                "weakpass_1",
                "SHORT_1A",
                "NoDigitsHere",
                "has1lower",
                "HAS1UPPER",
                "Bad-Symbol1A"
        };

        for (String password : passwords) {
            boolean strongByString = taskC1.isStrongWithStringMethods(password);
            boolean strongByStream = taskC1.isStrongWithStream(password);
            logger.info("Password '{}': String methods={}, Stream={}", password, strongByString, strongByStream);
        }
    }
}
