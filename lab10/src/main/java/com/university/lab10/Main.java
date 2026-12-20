package com.university.lab10;

import com.university.lab10.exception.InvalidNumberRecordException;
import com.university.lab10.exception.NoRecordsException;
import com.university.lab10.exception.NumbersFileException;
import com.university.lab10.exception.ValueOutOfRangeException;
import com.university.lab10.model.NumberRecord;
import com.university.lab10.service.NumbersFileProcessor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    private static final Path DEFAULT_INPUT = Path.of("input", "numbers.txt");

    public static void main(String[] args) {
        Path inputPath = args.length > 0 ? Path.of(args[0]) : DEFAULT_INPUT;

        logger.info("=== Lab 10 Started ===");
        logger.info("Input file: {}", inputPath.toAbsolutePath());

        NumbersFileProcessor processor = new NumbersFileProcessor();

        try {
            List<NumberRecord> records = processor.readRecords(inputPath);
            for (NumberRecord record : records) {
                logger.debug("Read record: {}", record);
            }

            logger.info("Успешно прочитано чисел: {}", records.size());

            double sum = processor.sum(records);
            double average = processor.average(records);
            logger.info("Сумма прочитанных чисел: {}", sum);
            logger.info("Среднее значение: {}", average);
        } catch (FileNotFoundException exception) {
            logger.error("Ошибка: файл не найден по заданному адресу. {}", exception.getMessage());
        } catch (ValueOutOfRangeException exception) {
            logger.error("Ошибка: недопустимое значение числа. {}", exception.getMessage());
        } catch (InvalidNumberRecordException exception) {
            logger.error("Ошибка: запись отсутствует или некорректна. {}", exception.getMessage());
        } catch (NoRecordsException exception) {
            logger.error("Ошибка: нет данных для обработки. {}", exception.getMessage());
        } catch (NumbersFileException exception) {
            logger.error("Ошибка обработки файла. {}", exception.getMessage());
        } catch (OutOfMemoryError error) {
            logger.error("Критическая ошибка: недостаточно памяти. {}", error.getMessage());
        } catch (IOException exception) {
            logger.error("Ошибка ввода-вывода. {}", exception.getMessage());
        }

        logger.info("=== Lab 10 Finished ===");
    }
}
