package com.university.publishing.model;

import com.university.publishing.interfaces.TextbookOperations;

public class Textbook extends AbstractPublication implements TextbookOperations {
    private final String subject;
    private boolean ministryApproved;
    private String approvalProtocol;
    private int practicalTasksCount;
    private String targetAudience;

    public Textbook(String title, String author, String subject) {
        super(title, author);
        this.subject = (subject == null || subject.isBlank()) ? "General Science" : subject.trim();
        this.ministryApproved = false;
        this.practicalTasksCount = 0;
        this.targetAudience = "University Students";
    }

    @Override
    public void approveByMinistry(String protocolNumber) {
        ensureContractSigned("approveByMinistry");
        if (protocolNumber == null || protocolNumber.isBlank()) {
            throw new IllegalArgumentException("Protocol number cannot be blank.");
        }
        this.ministryApproved = true;
        this.approvalProtocol = protocolNumber.trim();
        logger.info("[Textbook: {}] Approved by Ministry of Education. Protocol: {}", getTitle(), this.approvalProtocol);
    }

    @Override
    public void attachPracticalTasks(int tasksCount) {
        ensureNotTerminated("attachPracticalTasks");
        if (tasksCount < 0) {
            throw new IllegalArgumentException("Tasks count cannot be negative.");
        }
        this.practicalTasksCount = tasksCount;
        logger.info("[Textbook: {}] Attached {} practical tasks.", getTitle(), this.practicalTasksCount);
    }

    @Override
    public void setTargetAudience(String educationLevel) {
        if (educationLevel != null && educationLevel.isBlank() == false) {
            this.targetAudience = educationLevel.trim();
            logger.info("[Textbook: {}] Target audience set to '{}'.", getTitle(), this.targetAudience);
        }
    }

    @Override
    public boolean isMinistryApproved() {
        return ministryApproved;
    }

    public String getSubject() {
        return subject;
    }

    public String getApprovalProtocol() {
        return approvalProtocol;
    }

    public int getPracticalTasksCount() {
        return practicalTasksCount;
    }

    public String getTargetAudience() {
        return targetAudience;
    }
}
