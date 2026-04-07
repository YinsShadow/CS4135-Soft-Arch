package com.example.book_service.model;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private String availabilityStatus;

    public Book(int bookId, String title, String author, String availabilityStatus) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.availabilityStatus = availabilityStatus;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getAvailabilityStatus() { return availabilityStatus; }
}