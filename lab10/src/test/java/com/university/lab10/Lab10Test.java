package com.university.lab10;

import com.university.lab10.exception.InvalidNumberRecordException;
import com.university.lab10.exception.NoRecordsException;
import com.university.lab10.exception.ValueOutOfRangeException;
import com.university.lab10.model.NumberRecord;
import com.university.lab10.service.NumbersFileProcessor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Lab10Test {

    private final NumbersFileProcessor processor = new NumbersFileProcessor();

    private Path writeFile(Path dir, String content) throws IOException {
        Path file = dir.resolve("numbers.txt");
        Files.writeString(file, content, StandardCharsets.UTF_8);
        return file;
    }

    @Test
    void testParseRecordWithEnUsLocale() throws Exception {
        NumberRecord record = processor.parseRecord("1234.56;en-US", 1);

        assertEquals(1234.56, record.value(), 1e-9);
        assertEquals("en", record.locale().getLanguage());
    }

    @Test
    void testParseRecordWithGermanLocale() throws Exception {
        NumberRecord record = processor.parseRecord("1.234,56;de-DE", 1);

        assertEquals(1234.56, record.value(), 1e-9);
        assertEquals("de", record.locale().getLanguage());
    }

    @Test
    void testParseNegativeNumberWithRussianLocale() throws Exception {
        NumberRecord record = processor.parseRecord("-15,75;ru-RU", 1);

        assertEquals(-15.75, record.value(), 1e-9);
    }

    @Test
    void testReadRecordsComputesSumAndAverage(@TempDir Path tempDir) throws Exception {
        Path file = writeFile(tempDir, String.join("\n",
                "1234.56;en-US",
                "1234,56;ru-RU",
                "9876.54321;en-US",
                "-15,75;ru-RU"));

        List<NumberRecord> records = processor.readRecords(file);

        assertEquals(4, records.size());
        double expectedSum = 1234.56 + 1234.56 + 9876.54321 - 15.75;
        assertEquals(expectedSum, processor.sum(records), 1e-6);
        assertEquals(expectedSum / 4, processor.average(records), 1e-6);
    }

    @Test
    void testBlankLinesAreSkipped(@TempDir Path tempDir) throws Exception {
        Path file = writeFile(tempDir, "1234.56;en-US\n\n   \n9876,5;ru-RU\n");

        List<NumberRecord> records = processor.readRecords(file);

        assertEquals(2, records.size());
    }

    @Test
    void testMissingFileThrowsFileNotFound(@TempDir Path tempDir) {
        Path missing = tempDir.resolve("absent.txt");

        assertThrows(FileNotFoundException.class, () -> processor.readRecords(missing));
    }

    @Test
    void testInvalidNumberThrows() {
        assertThrows(InvalidNumberRecordException.class,
                () -> processor.parseRecord("abc;en-US", 5));
    }

    @Test
    void testMissingLocaleThrows() {
        assertThrows(InvalidNumberRecordException.class,
                () -> processor.parseRecord("1234.56", 2));
    }

    @Test
    void testValueNotMatchingLocaleThrows() {
        // Точка не является десятичным разделителем в русской локали.
        assertThrows(InvalidNumberRecordException.class,
                () -> processor.parseRecord("1234.56;ru-RU", 3));
    }

    @Test
    void testValueOutOfRangeThrows() {
        assertThrows(ValueOutOfRangeException.class,
                () -> processor.parseRecord("9999999999999999;en-US", 7));
    }

    @Test
    void testEmptyFileThrowsNoRecords(@TempDir Path tempDir) throws IOException {
        Path file = writeFile(tempDir, "\n\n   \n");

        assertThrows(NoRecordsException.class, () -> processor.readRecords(file));
    }

    @Test
    void testAverageOfEmptyListThrows() {
        assertThrows(NoRecordsException.class, () -> processor.average(List.of()));
    }
}
