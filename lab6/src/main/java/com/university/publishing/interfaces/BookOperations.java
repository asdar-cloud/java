package com.university.publishing.interfaces;

public interface BookOperations extends PrintPublication {
    void assignIsbn(String isbn);
    void designCover(String coverType, String artistName);
    String getIsbn();
}
