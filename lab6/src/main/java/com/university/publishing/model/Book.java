package com.university.publishing.model;

import com.university.publishing.interfaces.BookOperations;

public class Book extends AbstractPublication implements BookOperations {
    private final String genre;
    private String isbn;
    private String coverType;
    private String coverArtist;

    public Book(String title, String author, String genre) {
        super(title, author);
        this.genre = (genre == null || genre.isBlank()) ? "General" : genre.trim();
        this.coverType = "Softcover";
        this.coverArtist = "In-house designer";
    }

    @Override
    public void assignIsbn(String isbn) {
        ensureContractSigned("assignIsbn");
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN cannot be blank.");
        }
        this.isbn = isbn.trim();
        logger.info("[Book: {}] Assigned ISBN: {}", getTitle(), this.isbn);
    }

    @Override
    public void designCover(String coverType, String artistName) {
        ensureNotTerminated("designCover");
        if (coverType != null && coverType.isBlank() == false) {
            this.coverType = coverType.trim();
        }
        if (artistName != null && artistName.isBlank() == false) {
            this.coverArtist = artistName.trim();
        }
        logger.info("[Book: {}] Cover designed: type='{}', artist='{}'", getTitle(), this.coverType, this.coverArtist);
    }

    @Override
    public String getIsbn() {
        return isbn;
    }

    public String getGenre() {
        return genre;
    }

    public String getCoverType() {
        return coverType;
    }

    public String getCoverArtist() {
        return coverArtist;
    }
}
