package com.university.lab9.parser;

import com.university.lab9.model.Lexeme;
import com.university.lab9.model.Paragraph;
import com.university.lab9.model.PunctuationMark;
import com.university.lab9.model.Sentence;
import com.university.lab9.model.Text;
import com.university.lab9.model.Word;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Разбор текста на составные части: абзацы, предложения, лексемы.
 * Табуляции и последовательности пробелов заменяются одним пробелом.
 */
public class TextParser {

    private static final Pattern MULTIPLE_WHITESPACE = Pattern.compile("[ \\t\\x0B\\f\\r]+");
    private static final Pattern PARAGRAPH_SEPARATOR = Pattern.compile("\\n\\s*\\n+");
    private static final Pattern SENTENCE_SEPARATOR = Pattern.compile("(?<=[.!?…])\\s+");
    private static final Pattern LEXEME_PATTERN =
            Pattern.compile("[\\p{L}\\p{N}]+(?:[-'’][\\p{L}\\p{N}]+)*|[\\p{P}\\p{S}]");

    public Text parse(String source) {
        if (source == null) {
            throw new IllegalArgumentException("Source text must not be null.");
        }

        String unified = source.replace("\r\n", "\n").replace('\r', '\n');
        List<Paragraph> paragraphs = new ArrayList<>();

        for (String rawParagraph : PARAGRAPH_SEPARATOR.split(unified)) {
            String paragraphText = collapseWhitespace(rawParagraph);
            if (paragraphText.isEmpty()) {
                continue;
            }
            paragraphs.add(parseParagraph(paragraphText));
        }

        return new Text(paragraphs);
    }

    private String collapseWhitespace(String value) {
        String singleLine = value.replace('\n', ' ');
        return MULTIPLE_WHITESPACE.matcher(singleLine).replaceAll(" ").strip();
    }

    private Paragraph parseParagraph(String paragraphText) {
        List<Sentence> sentences = new ArrayList<>();
        for (String rawSentence : SENTENCE_SEPARATOR.split(paragraphText)) {
            String sentenceText = rawSentence.strip();
            if (sentenceText.isEmpty()) {
                continue;
            }
            sentences.add(parseSentence(sentenceText));
        }
        return new Paragraph(paragraphText, sentences);
    }

    private Sentence parseSentence(String sentenceText) {
        List<Lexeme> lexemes = new ArrayList<>();
        Matcher matcher = LEXEME_PATTERN.matcher(sentenceText);
        while (matcher.find()) {
            String token = matcher.group();
            if (Character.isLetterOrDigit(token.codePointAt(0))) {
                lexemes.add(new Word(token));
            } else {
                lexemes.add(new PunctuationMark(token));
            }
        }
        return new Sentence(sentenceText, lexemes);
    }
}
