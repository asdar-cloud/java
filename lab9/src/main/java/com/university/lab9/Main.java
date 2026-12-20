package com.university.lab9;

import com.university.lab9.io.TextFileService;
import com.university.lab9.model.Text;
import com.university.lab9.parser.TextParser;
import com.university.lab9.service.RepeatedWordsResult;
import com.university.lab9.service.RepeatedWordsService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    private static final Path DEFAULT_INPUT = Path.of("input", "text.txt");
    private static final Path DEFAULT_OUTPUT = Path.of("output", "result.txt");

    public static void main(String[] args) {
        Path inputPath = args.length > 0 ? Path.of(args[0]) : DEFAULT_INPUT;
        Path outputPath = args.length > 1 ? Path.of(args[1]) : DEFAULT_OUTPUT;

        logger.info("=== Lab 9 Started ===");
        logger.info("Input file:  {}", inputPath.toAbsolutePath());
        logger.info("Output file: {}", outputPath.toAbsolutePath());

        try {
            TextFileService fileService = new TextFileService();
            TextParser parser = new TextParser();
            RepeatedWordsService service = new RepeatedWordsService();

            String source = fileService.readText(inputPath);
            logger.debug("Read {} characters from the input file.", source.length());

            Text text = parser.parse(source);
            logger.info("Parsed text: {} paragraph(s), {} sentence(s).",
                    text.paragraphCount(), text.sentenceCount());

            RepeatedWordsResult result = service.findWordsInMostSentences(text);
            logger.info("Max sentences sharing an identical word: {}", result.maxSentenceCount());
            logger.debug("Words achieving the maximum: {}", result.words());

            String output = service.formatResult(result);
            fileService.writeText(outputPath, output);
            logger.info("Result successfully written to '{}'.", outputPath.toAbsolutePath());
        } catch (IOException exception) {
            logger.error("File processing error: {}", exception.getMessage(), exception);
        } catch (RuntimeException exception) {
            logger.error("Unexpected error while processing the text: {}", exception.getMessage(), exception);
        }

        logger.info("=== Lab 9 Finished ===");
    }
}
