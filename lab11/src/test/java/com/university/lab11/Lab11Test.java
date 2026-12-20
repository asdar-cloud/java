package com.university.lab11;

import com.university.lab11.controller.OperationResult;
import com.university.lab11.controller.TaskController;
import com.university.lab11.factory.TaskFactory;
import com.university.lab11.model.Priority;
import com.university.lab11.model.RecurrenceUnit;
import com.university.lab11.model.RecurringTask;
import com.university.lab11.model.SimpleTask;
import com.university.lab11.model.Task;
import com.university.lab11.model.TaskStatus;
import com.university.lab11.model.TaskType;
import com.university.lab11.repository.CsvTaskRepository;
import com.university.lab11.repository.TaskRepository;
import com.university.lab11.service.TaskObserver;
import com.university.lab11.service.TaskService;
import com.university.lab11.service.TaskStatistics;
import com.university.lab11.service.TaskValidator;
import com.university.lab11.service.ValidationException;
import com.university.lab11.service.strategy.DeadlineSortStrategy;
import com.university.lab11.service.strategy.PrioritySortStrategy;
import com.university.lab11.service.strategy.TitleSortStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class Lab11Test {

    private final TaskFactory factory = new TaskFactory();
    private final TaskValidator validator = new TaskValidator();

    private Task simpleTask(String id, String title, Priority priority, TaskStatus status, LocalDate deadline) {
        return new SimpleTask(id, title, "desc", priority, status, deadline, LocalDateTime.now());
    }

    @Test
    void testValidatorAcceptsValidTask() {
        Task task = simpleTask("1", "Valid title", Priority.MEDIUM, TaskStatus.TODO, LocalDate.now());
        assertDoesNotThrow(() -> validator.validate(task));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    void testValidatorRejectsBlankTitle(String title) {
        Task task = simpleTask("1", title, Priority.MEDIUM, TaskStatus.TODO, null);
        assertThrows(ValidationException.class, () -> validator.validate(task));
    }

    @Test
    void testValidatorRejectsTooLongTitle() {
        String title = "x".repeat(TaskValidator.MAX_TITLE_LENGTH + 1);
        Task task = simpleTask("1", title, Priority.MEDIUM, TaskStatus.TODO, null);
        assertThrows(ValidationException.class, () -> validator.validate(task));
    }

    @Test
    void testValidatorRejectsRecurringWithZeroInterval() {
        Task task = new RecurringTask("1", "Daily", "d", Priority.LOW, TaskStatus.TODO,
                null, LocalDateTime.now(), RecurrenceUnit.DAY, 0);
        assertThrows(ValidationException.class, () -> validator.validate(task));
    }

    @Test
    void testFactoryCreatesSimpleTaskWithDefaults() {
        Task task = factory.createNew(TaskType.SIMPLE, "Title", "desc",
                Priority.HIGH, LocalDate.now(), null, 0);

        assertInstanceOf(SimpleTask.class, task);
        assertNotNull(task.getId());
        assertEquals(TaskStatus.TODO, task.getStatus());
        assertEquals(TaskType.SIMPLE, task.getType());
    }

    @Test
    void testFactoryCreatesRecurringTask() {
        Task task = factory.createNew(TaskType.RECURRING, "Weekly", "desc",
                Priority.MEDIUM, null, RecurrenceUnit.WEEK, 2);

        assertInstanceOf(RecurringTask.class, task);
        RecurringTask recurring = (RecurringTask) task;
        assertEquals(RecurrenceUnit.WEEK, recurring.getRecurrenceUnit());
        assertEquals(2, recurring.getInterval());
        assertEquals(TaskType.RECURRING, recurring.getType());
    }

    @Test
    void testServiceCreateSavesAndNotifies() {
        TaskRepository repository = mock(TaskRepository.class);
        TaskObserver observer = mock(TaskObserver.class);
        TaskService service = new TaskService(repository, validator);
        service.addObserver(observer);

        Task task = simpleTask("1", "Do work", Priority.HIGH, TaskStatus.TODO, null);
        service.create(task);

        verify(repository, times(1)).save(task);
        verify(observer, times(1)).onTasksChanged();
    }

    @Test
    void testServiceCreateRejectsInvalidWithoutSaving() {
        TaskRepository repository = mock(TaskRepository.class);
        TaskService service = new TaskService(repository, validator);

        Task invalid = simpleTask("1", "  ", Priority.HIGH, TaskStatus.TODO, null);

        assertThrows(ValidationException.class, () -> service.create(invalid));
        verify(repository, never()).save(any());
    }

    @Test
    void testServiceUpdateMissingTaskThrows() {
        TaskRepository repository = mock(TaskRepository.class);
        when(repository.findById("1")).thenReturn(java.util.Optional.empty());
        TaskService service = new TaskService(repository, validator);

        Task task = simpleTask("1", "Title", Priority.LOW, TaskStatus.TODO, null);

        assertThrows(ValidationException.class, () -> service.update(task));
    }

    @Test
    void testServiceDeleteMissingReturnsFalse() {
        TaskRepository repository = mock(TaskRepository.class);
        when(repository.findById("x")).thenReturn(java.util.Optional.empty());
        TaskService service = new TaskService(repository, validator);

        assertFalse(service.delete("x"));
        verify(repository, never()).deleteById(any());
    }

    @Test
    void testServiceSearchMatchesTitleAndDescription() {
        TaskRepository repository = mock(TaskRepository.class);
        Task first = simpleTask("1", "Buy milk", Priority.LOW, TaskStatus.TODO, null);
        Task second = simpleTask("2", "Read book", Priority.LOW, TaskStatus.TODO, null);
        when(repository.findAll()).thenReturn(List.of(first, second));
        TaskService service = new TaskService(repository, validator);

        List<Task> result = service.search("milk");
        assertEquals(1, result.size());
        assertEquals("1", result.get(0).getId());
    }

    @Test
    void testPrioritySortStrategyOrdersByWeightDescending() {
        List<Task> tasks = List.of(
                simpleTask("1", "A", Priority.LOW, TaskStatus.TODO, null),
                simpleTask("2", "B", Priority.CRITICAL, TaskStatus.TODO, null),
                simpleTask("3", "C", Priority.MEDIUM, TaskStatus.TODO, null));

        List<Task> sorted = new PrioritySortStrategy().sort(tasks);

        assertEquals(List.of("2", "3", "1"), sorted.stream().map(Task::getId).toList());
    }

    @Test
    void testDeadlineSortStrategyPlacesNullsLast() {
        List<Task> tasks = List.of(
                simpleTask("1", "A", Priority.LOW, TaskStatus.TODO, null),
                simpleTask("2", "B", Priority.LOW, TaskStatus.TODO, LocalDate.of(2026, 1, 10)),
                simpleTask("3", "C", Priority.LOW, TaskStatus.TODO, LocalDate.of(2026, 1, 5)));

        List<Task> sorted = new DeadlineSortStrategy().sort(tasks);

        assertEquals(List.of("3", "2", "1"), sorted.stream().map(Task::getId).toList());
    }

    @Test
    void testTitleSortStrategyCaseInsensitive() {
        List<Task> tasks = List.of(
                simpleTask("1", "banana", Priority.LOW, TaskStatus.TODO, null),
                simpleTask("2", "Apple", Priority.LOW, TaskStatus.TODO, null),
                simpleTask("3", "cherry", Priority.LOW, TaskStatus.TODO, null));

        List<Task> sorted = new TitleSortStrategy().sort(tasks);

        assertEquals(List.of("2", "1", "3"), sorted.stream().map(Task::getId).toList());
    }

    @Test
    void testStatisticsCountingAndOverdue() {
        LocalDate today = LocalDate.of(2026, 2, 1);
        List<Task> tasks = List.of(
                simpleTask("1", "A", Priority.HIGH, TaskStatus.TODO, LocalDate.of(2026, 1, 1)),
                simpleTask("2", "B", Priority.HIGH, TaskStatus.DONE, LocalDate.of(2026, 1, 1)),
                simpleTask("3", "C", Priority.LOW, TaskStatus.IN_PROGRESS, LocalDate.of(2026, 3, 1)));

        TaskStatistics statistics = TaskStatistics.of(tasks, today);

        assertEquals(3, statistics.total());
        assertEquals(1L, statistics.byStatus().get(TaskStatus.TODO));
        assertEquals(2L, statistics.byPriority().get(Priority.HIGH));
        assertEquals(1, statistics.overdue());
    }

    @Test
    void testOverdueIgnoresFinishedTasks() {
        LocalDate today = LocalDate.of(2026, 2, 1);
        Task done = simpleTask("1", "A", Priority.LOW, TaskStatus.DONE, LocalDate.of(2026, 1, 1));
        assertFalse(done.isOverdue(today));
    }

    @Test
    void testControllerReturnsFailureResultOnValidationError() {
        TaskRepository repository = mock(TaskRepository.class);
        TaskService service = new TaskService(repository, validator);
        TaskController controller = new TaskController(service, factory);

        OperationResult result = controller.createTask(TaskType.SIMPLE, "   ", "desc",
                Priority.LOW, null, null, 0);

        assertFalse(result.success());
        assertNotNull(result.message());
        verify(repository, never()).save(any());
    }

    @Test
    void testControllerDeletesTask() {
        TaskRepository repository = mock(TaskRepository.class);
        Task task = simpleTask("1", "Title", Priority.LOW, TaskStatus.TODO, null);
        when(repository.findById("1")).thenReturn(java.util.Optional.of(task));
        TaskService service = new TaskService(repository, validator);
        TaskController controller = new TaskController(service, factory);

        OperationResult result = controller.deleteTask("1");

        assertTrue(result.success());
        verify(repository, times(1)).deleteById("1");
    }

    @Test
    void testCsvRepositoryRoundTrip(@TempDir Path tempDir) {
        Path file = tempDir.resolve("tasks.csv");
        CsvTaskRepository repository = new CsvTaskRepository(file, factory);

        Task simple = factory.createNew(TaskType.SIMPLE, "Report, \"final\"", "line1\nline2",
                Priority.HIGH, LocalDate.of(2026, 5, 1), null, 0);
        Task recurring = factory.createNew(TaskType.RECURRING, "Standup", "daily sync",
                Priority.MEDIUM, null, RecurrenceUnit.DAY, 1);
        repository.save(simple);
        repository.save(recurring);

        CsvTaskRepository reloaded = new CsvTaskRepository(file, factory);
        List<Task> tasks = reloaded.findAll();

        assertEquals(2, tasks.size());
        Task loadedSimple = reloaded.findById(simple.getId()).orElseThrow();
        assertEquals("Report, \"final\"", loadedSimple.getTitle());
        assertEquals("line1\nline2", loadedSimple.getDescription());
        assertEquals(Priority.HIGH, loadedSimple.getPriority());

        RecurringTask loadedRecurring = (RecurringTask) reloaded.findById(recurring.getId()).orElseThrow();
        assertEquals(RecurrenceUnit.DAY, loadedRecurring.getRecurrenceUnit());
        assertEquals(1, loadedRecurring.getInterval());
    }

    @Test
    void testCsvRepositoryDeletePersists(@TempDir Path tempDir) {
        Path file = tempDir.resolve("tasks.csv");
        CsvTaskRepository repository = new CsvTaskRepository(file, factory);
        Task task = factory.createNew(TaskType.SIMPLE, "Temp", "", Priority.LOW, null, null, 0);
        repository.save(task);

        repository.deleteById(task.getId());

        CsvTaskRepository reloaded = new CsvTaskRepository(file, factory);
        assertTrue(reloaded.findAll().isEmpty());
    }
}
