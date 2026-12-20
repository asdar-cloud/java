package com.university.lab9.io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Чтение исходного текста из файла и запись результата в файл.
 */
public class TextFileService {

    public String readText(Path path) throws IOException {
        if (path == null) {
            throw new IllegalArgumentException("Path must not be null.");
        }
        if (!Files.exists(path)) {
            throw new IOException("Файл не найден: " + path.toAbsolutePath());
        }
        return Files.readString(path, StandardCharsets.UTF_8);
    }

    public void writeText(Path path, String content) throws IOException {
        if (path == null) {
            throw new IllegalArgumentException("Path must not be null.");
        }
        if (content == null) {
            throw new IllegalArgumentException("Content must not be null.");
        }
        Path parent = path.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(path, content, StandardCharsets.UTF_8);
    }
}
