package com.university.notepad.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Notepad {
    private static final Logger logger = LogManager.getLogger(Notepad.class);

    private final String owner;
    private final Map<LocalDate, DailySheet> sheetsByDate;

    public Notepad(String owner) {
        if (owner == null || owner.isBlank()) {
            logger.warn("Empty notepad owner provided. Using default 'Default Owner'.");
            this.owner = "Default Owner";
        } else {
            this.owner = owner.trim();
        }
        this.sheetsByDate = new LinkedHashMap<>();
        logger.info("Created Notepad for owner: {}", this.owner);
    }

    public String getOwner() {
        return owner;
    }

    public Entry addEntry(LocalDate date, LocalTime time, String title, String content, int priority) {
        if (date == null) {
            logger.error("Cannot add entry: date is null.");
            throw new IllegalArgumentException("Date cannot be null.");
        }
        DailySheet sheet = sheetsByDate.computeIfAbsent(date, DailySheet::new);
        Entry entry = sheet.createAndAddEntry(time, title, content, priority);
        logger.debug("Added entry on {} to notepad '{}': {}", date, owner, entry);
        return entry;
    }

    public List<Entry> getEntriesByDate(LocalDate date) {
        DailySheet sheet = sheetsByDate.get(date);
        if (sheet == null) {
            logger.debug("No entries found for date {}", date);
            return Collections.emptyList();
        }
        return sheet.getEntries();
    }

    public List<Entry> getAllEntries() {
        List<Entry> result = new ArrayList<>();
        for (DailySheet sheet : sheetsByDate.values()) {
            result.addAll(sheet.getEntries());
        }
        return Collections.unmodifiableList(result);
    }

    public int getDatesCount() {
        return sheetsByDate.size();
    }

    public List<Entry> findEntries(EntryFilter filter) {
        Objects.requireNonNull(filter, "Filter cannot be null.");
        List<Entry> matched = new ArrayList<>();
        for (DailySheet sheet : sheetsByDate.values()) {
            for (Entry entry : sheet.getEntries()) {
                if (filter.matches(entry)) {
                    matched.add(entry);
                }
            }
        }
        logger.info("Filter search completed. Matched {} entries.", matched.size());
        return matched;
    }

    public void processEntries(EntryFilter filter, EntryAction action) {
        Objects.requireNonNull(filter, "Filter cannot be null.");
        Objects.requireNonNull(action, "Action cannot be null.");
        logger.info("Executing action '{}' on filtered entries...", action.getActionName());
        for (Entry entry : findEntries(filter)) {
            action.execute(entry);
        }
    }

    public class DailySheet {
        private final LocalDate date;
        private final List<Entry> entries;

        private DailySheet(LocalDate date) {
            this.date = date;
            this.entries = new ArrayList<>();
        }

        public LocalDate getDate() {
            return date;
        }

        public String getNotepadOwner() {
            return Notepad.this.owner;
        }

        private Entry createAndAddEntry(LocalTime time, String title, String content, int priority) {
            Entry entry = new Entry(this.date, time, title, content, priority);
            entries.add(entry);
            return entry;
        }

        public List<Entry> getEntries() {
            return Collections.unmodifiableList(entries);
        }
    }

    public class Entry {
        private final LocalDate date;
        private final LocalTime time;
        private final String title;
        private final String content;
        private final int priority;
        private boolean completed;

        private Entry(LocalDate date, LocalTime time, String title, String content, int priority) {
            this.date = date;
            this.time = (time != null) ? time : LocalTime.NOON;
            this.title = (title == null || title.isBlank()) ? "Untitled" : title.trim();
            this.content = (content == null) ? "" : content.trim();
            this.priority = (priority < 1 || priority > 5) ? 3 : priority;
            this.completed = false;
        }

        public LocalDate getDate() {
            return date;
        }

        public String getNotepadOwner() {
            return Notepad.this.owner;
        }

        public LocalTime getTime() {
            return time;
        }

        public String getTitle() {
            return title;
        }

        public String getContent() {
            return content;
        }

        public int getPriority() {
            return priority;
        }

        public boolean isCompleted() {
            return completed;
        }

        public void markCompleted() {
            this.completed = true;
            logger.debug("Entry '{}' on {} marked as completed.", title, getDate());
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Entry entry = (Entry) o;
            return priority == entry.priority
                    && completed == entry.completed
                    && Objects.equals(date, entry.date)
                    && Objects.equals(time, entry.time)
                    && Objects.equals(title, entry.title)
                    && Objects.equals(content, entry.content);
        }

        @Override
        public int hashCode() {
            return Objects.hash(date, time, title, content, priority, completed);
        }

        @Override
        public String toString() {
            return String.format("[%s %s] (P%d, done=%b) %s: %s [owner=%s]",
                    date, time, priority, completed, title, content, getNotepadOwner());
        }
    }
}
