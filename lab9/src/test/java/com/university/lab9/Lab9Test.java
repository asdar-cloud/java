package com.university.lab9;

import com.university.lab9.io.TextFileService;
import com.university.lab9.model.Paragraph;
import com.university.lab9.model.Sentence;
import com.university.lab9.model.Symbol;
import com.university.lab9.model.Text;
import com.university.lab9.model.Word;
import com.university.lab9.parser.TextParser;
import com.university.lab9.service.RepeatedWordsResult;
import com.university.lab9.service.RepeatedWordsService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Lab9Test {

    private final TextParser parser = new TextParser();
    private final RepeatedWordsService service = new RepeatedWordsService();

    @Test
    void testParserCollapsesWhitespace() {
        Text text = parser.parse("Hello\tworld    from   Java.");
        assertEquals("Hello world from Java.", text.getSentences().get(0).getText());
    }

    @Test
    void testParserSplitsParagraphsAndSentences() {
        Text text = parser.parse("First sentence. Second sentence.\n\nThird paragraph here!");
        assertEquals(2, text.paragraphCount());
        assertEquals(3, text.sentenceCount());

        Paragraph second = text.getParagraphs().get(1);
        assertEquals(1, second.getSentences().size());
    }

    @Test
    void testParserBuildsWordsAndPunctuation() {
        Text text = parser.parse("Cat, dog!");
        Sentence sentence = text.getSentences().get(0);

        List<Word> words = sentence.getWords();
        assertEquals(2, words.size());
        assertEquals("Cat", words.get(0).getText());
        assertEquals("dog", words.get(1).getText());
        assertEquals(4, sentence.getLexemes().size());
        assertFalse(sentence.getLexemes().get(1).isWord());
    }

    @Test
    void testSymbolCategories() {
        assertTrue(Symbol.of('A').isLetter());
        assertTrue(Symbol.of('7').isDigit());
        assertTrue(Symbol.of(' ').isWhitespace());
        assertTrue(Symbol.of('!').isPunctuation());
        assertTrue(Symbol.of('я').isLetter());
    }

    @Test
    void testFindWordsInMostSentences() {
        Text text = parser.parse(
                "Программа работает. Маленькая программа спит.\n\nСтарая программа устала, программа отдыхает.");
        RepeatedWordsResult result = service.findWordsInMostSentences(text);

        assertEquals(3, result.maxSentenceCount());
        assertEquals(List.of("программа"), result.words());
        assertTrue(result.hasRepetitions());
    }

    @Test
    void testWordAppearingTwiceInOneSentenceCountsOnce() {
        Text text = parser.parse("Cat and cat play. A dog runs.");
        RepeatedWordsResult result = service.findWordsInMostSentences(text);

        assertEquals(1, result.maxSentenceCount());
        assertFalse(result.hasRepetitions());
    }

    @Test
    void testCaseInsensitiveMatching() {
        Text text = parser.parse("CAT runs fast. The cat sleeps. Cat eats.");
        RepeatedWordsResult result = service.findWordsInMostSentences(text);

        assertEquals(3, result.maxSentenceCount());
        assertEquals(List.of("cat"), result.words());
    }

    @Test
    void testNoRepetitionsMessage() {
        Text text = parser.parse("Alpha beta. Gamma delta.");
        String output = service.formatResult(service.findWordsInMostSentences(text));

        assertTrue(output.contains("Повторяющихся слов"));
    }

    @Test
    void testFormatResultContainsCountAndWord() {
        Text text = parser.parse("Word here. Word there. Other.");
        String output = service.formatResult(service.findWordsInMostSentences(text));

        assertTrue(output.contains("Всего предложений в тексте: 3"));
        assertTrue(output.contains("Наибольшее количество предложений с одинаковым словом: 2"));
        assertTrue(output.contains("- word"));
    }

    @Test
    void testFileServiceRoundTrip(@TempDir Path tempDir) throws IOException {
        TextFileService fileService = new TextFileService();
        Path file = tempDir.resolve("out.txt");

        fileService.writeText(file, "Содержимое\nвторая строка");
        assertEquals("Содержимое\nвторая строка", fileService.readText(file));
    }

    @Test
    void testFileServiceMissingFileThrows(@TempDir Path tempDir) {
        TextFileService fileService = new TextFileService();
        Path missing = tempDir.resolve("does-not-exist.txt");

        assertThrows(IOException.class, () -> fileService.readText(missing));
    }

    @Test
    void testNullSourceThrows() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse(null));
    }
}
