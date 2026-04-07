package com.example.book_service.model;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String availabilityStatus;

    public Book(String bookId, String title, String author, String availabilityStatus) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.availabilityStatus = availabilityStatus;
    }

    // Getters and Setters
    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getAvailabilityStatus() { return availabilityStatus; }
    public void setAvailabilityStatus(String availabilityStatus) { this.availabilityStatus = availabilityStatus; }
}