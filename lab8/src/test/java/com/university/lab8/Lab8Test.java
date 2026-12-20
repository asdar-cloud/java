package com.university.lab8;

import com.university.lab8.service.TaskA1KthLetterReplacementService;
import com.university.lab8.service.TaskA2AlphabetNumbersService;
import com.university.lab8.service.TaskC1StrongPasswordService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Lab8Test {

    private static final String NL = System.lineSeparator();

    @Test
    void testTaskA1ReplacementBothWays() {
        TaskA1KthLetterReplacementService service = new TaskA1KthLetterReplacementService();

        String text = "Java makes code";
        int k = 2;
        char symbol = '#';

        String expected = "J#va m#kes c#de";
        assertEquals(expected, service.replaceKthLetterWithStringMethods(text, k, symbol));
        assertEquals(expected, service.replaceKthLetterWithStream(text, k, symbol));
    }

    @Test
    void testTaskA1WordShorterThanKIsUnchanged() {
        TaskA1KthLetterReplacementService service = new TaskA1KthLetterReplacementService();

        String text = "ab abc abcd";
        int k = 3;
        char symbol = '*';

        String expected = "ab ab* ab*d";
        assertEquals(expected, service.replaceKthLetterWithStringMethods(text, k, symbol));
        assertEquals(expected, service.replaceKthLetterWithStream(text, k, symbol));
    }

    @Test
    void testTaskA1BothWaysAgree() {
        TaskA1KthLetterReplacementService service = new TaskA1KthLetterReplacementService();

        String text = "Hello, world! Programming is fun.";
        for (int k = 1; k <= 12; k++) {
            assertEquals(
                    service.replaceKthLetterWithStringMethods(text, k, '@'),
                    service.replaceKthLetterWithStream(text, k, '@'));
        }
    }

    @Test
    void testTaskA2LatinBothWays() {
        TaskA2AlphabetNumbersService service = new TaskA2AlphabetNumbersService();

        assertEquals("H  e   l   l   o" + NL + "8  5  12  12  15", service.encodeWithStringMethods("Hello"));
        assertEquals("H  e   l   l   o" + NL + "8  5  12  12  15", service.encodeWithStream("Hello"));
    }

    @Test
    void testTaskA2CyrillicBothWays() {
        TaskA2AlphabetNumbersService service = new TaskA2AlphabetNumbersService();

        assertEquals(" П   р   и  в  е   т" + NL + "17  18  10  3  6  20", service.encodeWithStringMethods("Привет"));
        assertEquals(" П   р   и  в  е   т" + NL + "17  18  10  3  6  20", service.encodeWithStream("Привет"));
    }

    @Test
    void testTaskA2AlphabetPositions() {
        TaskA2AlphabetNumbersService service = new TaskA2AlphabetNumbersService();

        assertEquals(1, service.alphabetPosition("A"));
        assertEquals(26, service.alphabetPosition("z"));
        assertEquals(1, service.alphabetPosition("А"));
        assertEquals(33, service.alphabetPosition("я"));
        assertEquals(7, service.alphabetPosition("Ё"));
    }

    @Test
    void testTaskC1StrongPasswords() {
        TaskC1StrongPasswordService service = new TaskC1StrongPasswordService();

        assertTrue(service.isStrongWithStringMethods("StrongPass_1"));
        assertTrue(service.isStrongWithStream("StrongPass_1"));
        assertTrue(service.isStrongWithStringMethods("aB1________"));
        assertTrue(service.isStrongWithStream("aB1________"));
    }

    @Test
    void testTaskC1WeakPasswords() {
        TaskC1StrongPasswordService service = new TaskC1StrongPasswordService();

        String[] weakPasswords = {
                null,
                "Short_1A",
                "noDigitsHere",
                "NODIGITS_HERE",
                "alllower_1",
                "ALLUPPER_1",
                "Bad-Symbol1A",
                "With Space1A"
        };

        for (String password : weakPasswords) {
            assertFalse(service.isStrongWithStringMethods(password), "String methods: " + password);
            assertFalse(service.isStrongWithStream(password), "Stream: " + password);
        }
    }

    @Test
    void testTaskC1BothWaysAgree() {
        TaskC1StrongPasswordService service = new TaskC1StrongPasswordService();

        String[] passwords = {
                "StrongPass_1", "weak_1a", "SHORT1A", "aB1________",
                "NoDigits", "1234567890", "_____abcD1", "Ab1", "Abcdefghij"
        };

        for (String password : passwords) {
            assertEquals(
                    service.isStrongWithStringMethods(password),
                    service.isStrongWithStream(password),
                    "Mismatch for: " + password);
        }
    }
}
