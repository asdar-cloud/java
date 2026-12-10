package com.university.publishing.interfaces;

public interface TextbookOperations extends PrintPublication {
    void approveByMinistry(String protocolNumber);
    void attachPracticalTasks(int tasksCount);
    void setTargetAudience(String educationLevel);
    boolean isMinistryApproved();
}
