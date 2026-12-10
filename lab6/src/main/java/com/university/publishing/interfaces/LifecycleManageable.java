package com.university.publishing.interfaces;

public interface LifecycleManageable {
    void cancel(String reason);
    void reopen();
    void close();
}
