package com.university.publishing.interfaces;

public interface MagazineOperations extends PrintPublication {
    void assignIssn(String issn);
    void scheduleIssue(int issueNumber, String releaseMonth);
    void approveAdvertisingBlock(int adPagesCount);
    int getIssueNumber();
}
