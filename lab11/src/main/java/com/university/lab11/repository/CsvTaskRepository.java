package com.university.lab11.repository;

import com.university.lab11.factory.TaskFactory;
import com.university.lab11.model.Priority;
import com.university.lab11.model.RecurrenceUnit;
import com.university.lab11.model.RecurringTask;
import com.university.lab11.model.Task;
import com.university.lab11.model.TaskStatus;
import com.university.lab11.model.TaskType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Хранилище задач в CSV-файле. Данные сохраняются между запусками приложения.
 */
public class CsvTaskRepository implements TaskRepository {

    private static final Logger logger = LogManager.getLogger(CsvTaskRepository.class);

    private static final String HEADER =
            "type,id,title,description,priority,status,deadline,createdAt,recurrenceUnit,interval";

    private final Path file;
    private final TaskFactory factory;
    private final Map<String, Task> tasks = new LinkedHashMap<>();

    public CsvTaskRepository(Path file, TaskFactory factory) {
        this.file = file;
        this.factory = factory;
        load();
    }

    private void load() {
        if (!Files.exists(file)) {
            logger.info("Storage file does not exist yet, starting with an empty list: {}", file);
            return;
        }
        try {
            String content = Files.readString(file, StandardCharsets.UTF_8);
            List<List<String>> records = CsvUtils.parse(content);
            int index = 0;
            for (List<String> fields : records) {
                index++;
                if (index == 1 && !fields.isEmpty() && "type".equals(fields.get(0))) {
                    continue;
                }
                if (fields.size() == 1 && fields.get(0).isBlank()) {
                    continue;
                }
                try {
                    Task task = parseTask(fields);
                    tasks.put(task.getId(), task);
                } catch (RuntimeException exception) {
                    logger.warn("Skipping malformed record #{}: {}", index, exception.getMessage());
                }
            }
            logger.info("Loaded {} task(s) from {}", tasks.size(), file);
        } catch (IOException exception) {
            logger.error("Failed to read storage file {}: {}", file, exception.getMessage());
        }
    }

    private Task parseTask(List<String> fields) {
        if (fields.size() < 10) {
            throw new IllegalArgumentException("expected 10 fields but found " + fields.size());
        }

        TaskType type = TaskType.valueOf(fields.get(0));
        String id = fields.get(1);
        String title = fields.get(2);
        String description = fields.get(3);
        Priority priority = Priority.valueOf(fields.get(4));
        TaskStatus status = TaskStatus.valueOf(fields.get(5));
        LocalDate deadline = fields.get(6).isBlank() ? null : LocalDate.parse(fields.get(6));
        LocalDateTime createdAt = LocalDateTime.parse(fields.get(7));
        RecurrenceUnit unit = fields.get(8).isBlank() ? null : RecurrenceUnit.valueOf(fields.get(8));
        int interval = fields.get(9).isBlank() ? 0 : Integer.parseInt(fields.get(9));

        return factory.fromStoredFields(type, id, title, description, priority, status,
                deadline, createdAt, unit, interval);
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    @Override
    public Optional<Task> findById(String id) {
        return Optional.ofNullable(tasks.get(id));
    }

    @Override
    public synchronized void save(Task task) {
        tasks.put(task.getId(), task);
        persist();
        logger.debug("Saved task {}", task.getId());
    }

    @Override
    public synchronized void deleteById(String id) {
        if (tasks.remove(id) != null) {
            persist();
            logger.debug("Deleted task {}", id);
        }
    }

    private void persist() {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        for (Task task : tasks.values()) {
            lines.add(toLine(task));
        }
        try {
            Path parent = file.toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.write(file, lines, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            logger.error("Failed to persist tasks to {}: {}", file, exception.getMessage());
            throw new IllegalStateException("Не удалось сохранить данные: " + exception.getMessage(), exception);
        }
    }

    private String toLine(Task task) {
        List<String> fields = new ArrayList<>();
        fields.add(task.getType().name());
        fields.add(task.getId());
        fields.add(task.getTitle());
        fields.add(task.getDescription());
        fields.add(task.getPriority() == null ? "" : task.getPriority().name());
        fields.add(task.getStatus() == null ? "" : task.getStatus().name());
        fields.add(task.getDeadline() == null ? "" : task.getDeadline().toString());
        fields.add(task.getCreatedAt().toString());
        if (task instanceof RecurringTask recurringTask) {
            fields.add(recurringTask.getRecurrenceUnit() == null
                    ? "" : recurringTask.getRecurrenceUnit().name());
            fields.add(String.valueOf(recurringTask.getInterval()));
        } else {
            fields.add("");
            fields.add("");
        }
        return CsvUtils.toLine(fields);
    }

    public Path getFile() {
        return file;
    }
}
