package com.university.notepad.model;

public interface EntryAction {
    void execute(Notepad.Entry entry);
    String getActionName();
}
