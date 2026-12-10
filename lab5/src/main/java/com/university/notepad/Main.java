// Создать класс Notepad с внутренним классом или классами, с помощью объектов которого могут храниться несколько записей на одну дату.

package com.university.notepad;

import com.university.notepad.model.EntryAction;
import com.university.notepad.model.EntryFilter;
import com.university.notepad.model.Notepad;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== Notepad Application (Lab 5) Started ===");

        Notepad notepad = new Notepad("Ilya");

        LocalDate today = LocalDate.of(2026, 11, 29);
        LocalDate tomorrow = LocalDate.of(2026, 11, 30);

        notepad.addEntry(today, LocalTime.of(9, 30), "Lecture", "Differential equations", 4);
        notepad.addEntry(today, LocalTime.of(14, 0), "Java Lab 5", "Finish inner and anonymous classes", 5);
        notepad.addEntry(today, LocalTime.of(19, 0), "Workout", "Evening gym session", 3);
        notepad.addEntry(tomorrow, LocalTime.of(10, 15), "Go Course", "APK static analyzer prototype", 5);
        notepad.addEntry(tomorrow, LocalTime.of(16, 45), "Meeting", "Student committee sync", 2);

        logger.info("--- Entries on {} (multiple entries per single date) ---", today);
        for (Notepad.Entry entry : notepad.getEntriesByDate(today)) {
            logger.info("  {}", entry);
        }

        EntryFilter highPriorityFilter = new EntryFilter() {
            @Override
            public boolean matches(Notepad.Entry entry) {
                return entry.getPriority() >= 5;
            }
        };

        List<Notepad.Entry> urgentEntries = notepad.findEntries(highPriorityFilter);
        logger.info("--- Urgent Entries (found via Anonymous Class EntryFilter) ---");
        for (Notepad.Entry entry : urgentEntries) {
            logger.info("  {}", entry);
        }

        notepad.processEntries(
                new EntryFilter() {
                    @Override
                    public boolean matches(Notepad.Entry entry) {
                        return entry.getDate().equals(today) && entry.isCompleted() == false;
                    }
                },
                new EntryAction() {
                    @Override
                    public void execute(Notepad.Entry entry) {
                        entry.markCompleted();
                        logger.info("Completed via Anonymous EntryAction: {}", entry.getTitle());
                    }

                    @Override
                    public String getActionName() {
                        return "MarkTodayEntriesCompleted";
                    }
                }
        );

        logger.info("--- All Entries After Processing ---");
        for (Notepad.Entry entry : notepad.getAllEntries()) {
            logger.info("  {}", entry);
        }

        logger.info("=== Notepad Application Finished ===");
    }
}
