package com.university.notepad.model;

@FunctionalInterface
public interface EntryFilter {
    boolean matches(Notepad.Entry entry);
}
