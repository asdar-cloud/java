package com.university.publishing.model;

import com.university.publishing.interfaces.MagazineOperations;

public class Magazine extends AbstractPublication implements MagazineOperations {
    private String issn;
    private int issueNumber;
    private String releaseMonth;
    private int adPagesCount;

    public Magazine(String title, String editorInChief) {
        super(title, editorInChief);
        this.issueNumber = 1;
        this.releaseMonth = "January";
        this.adPagesCount = 0;
    }

    @Override
    public void assignIssn(String issn) {
        ensureContractSigned("assignIssn");
        if (issn == null || issn.isBlank()) {
            throw new IllegalArgumentException("ISSN cannot be blank.");
        }
        this.issn = issn.trim();
        logger.info("[Magazine: {}] Assigned ISSN: {}", getTitle(), this.issn);
    }

    @Override
    public void scheduleIssue(int issueNumber, String releaseMonth) {
        ensureNotTerminated("scheduleIssue");
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be positive.");
        }
        this.issueNumber = issueNumber;
        if (releaseMonth != null && releaseMonth.isBlank() == false) {
            this.releaseMonth = releaseMonth.trim();
        }
        logger.info("[Magazine: {}] Scheduled issue #{} for {}", getTitle(), this.issueNumber, this.releaseMonth);
    }

    @Override
    public void approveAdvertisingBlock(int adPagesCount) {
        ensureNotTerminated("approveAdvertisingBlock");
        if (adPagesCount < 0) {
            throw new IllegalArgumentException("Advertising pages count cannot be negative.");
        }
        this.adPagesCount = adPagesCount;
        logger.info("[Magazine: {}] Approved advertising block: {} pages.", getTitle(), this.adPagesCount);
    }

    @Override
    public int getIssueNumber() {
        return issueNumber;
    }

    public String getIssn() {
        return issn;
    }

    public String getReleaseMonth() {
        return releaseMonth;
    }

    public int getAdPagesCount() {
        return adPagesCount;
    }
}
