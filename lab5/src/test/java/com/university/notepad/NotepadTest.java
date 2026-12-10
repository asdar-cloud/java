package com.university.notepad;

import com.university.notepad.model.EntryAction;
import com.university.notepad.model.EntryFilter;
import com.university.notepad.model.Notepad;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NotepadTest {

    private Notepad notepad;
    private LocalDate date1;
    private LocalDate date2;

    @BeforeEach
    void setUp() {
        notepad = new Notepad("TestUser");
        date1 = LocalDate.of(2026, 11, 29);
        date2 = LocalDate.of(2026, 11, 30);
    }

    @Test
    void testMultipleEntriesOnSameDate() {
        notepad.addEntry(date1, LocalTime.of(10, 0), "Task 1", "First task", 3);
        notepad.addEntry(date1, LocalTime.of(12, 0), "Task 2", "Second task", 4);
        notepad.addEntry(date2, LocalTime.of(15, 0), "Task 3", "Other day task", 2);

        List<Notepad.Entry> date1Entries = notepad.getEntriesByDate(date1);
        assertEquals(2, date1Entries.size());
        assertEquals("Task 1", date1Entries.get(0).getTitle());
        assertEquals("Task 2", date1Entries.get(1).getTitle());
        assertEquals(date1, date1Entries.get(0).getDate());
        assertEquals("TestUser", date1Entries.get(0).getNotepadOwner());
        assertEquals(2, notepad.getDatesCount());
    }

    @Test
    void testInnerClassValidationAndDefaults() {
        Notepad defaultNotepad = new Notepad("   ");
        assertEquals("Default Owner", defaultNotepad.getOwner());

        Notepad.Entry entry = defaultNotepad.addEntry(date1, null, "", null, 99);
        assertEquals(LocalTime.NOON, entry.getTime());
        assertEquals("Untitled", entry.getTitle());
        assertEquals("", entry.getContent());
        assertEquals(3, entry.getPriority());
        assertFalse(entry.isCompleted());
    }

    @Test
    void testNullDateThrowsException() {
        assertThrows(IllegalArgumentException.class, () ->
                notepad.addEntry(null, LocalTime.NOON, "Title", "Body", 3));
    }

    @Test
    void testAnonymousClassFilterAndAction() {
        notepad.addEntry(date1, LocalTime.of(9, 0), "Low", "Body", 1);
        notepad.addEntry(date1, LocalTime.of(11, 0), "High", "Body", 5);
        notepad.addEntry(date2, LocalTime.of(14, 0), "High 2", "Body", 5);

        List<Notepad.Entry> filtered = notepad.findEntries(new EntryFilter() {
            @Override
            public boolean matches(Notepad.Entry entry) {
                return entry.getPriority() == 5;
            }
        });
        assertEquals(2, filtered.size());

        notepad.processEntries(
                new EntryFilter() {
                    @Override
                    public boolean matches(Notepad.Entry entry) {
                        return entry.getDate().equals(date1) && entry.getPriority() == 5;
                    }
                },
                new EntryAction() {
                    @Override
                    public void execute(Notepad.Entry entry) {
                        entry.markCompleted();
                    }

                    @Override
                    public String getActionName() {
                        return "CompleteHighPriority";
                    }
                }
        );

        assertTrue(filtered.get(0).isCompleted());
        assertFalse(filtered.get(1).isCompleted());
    }

    @Test
    void testEmptyDateReturnsEmptyList() {
        List<Notepad.Entry> entries = notepad.getEntriesByDate(LocalDate.of(2030, 1, 1));
        assertTrue(entries.isEmpty());
    }
}
