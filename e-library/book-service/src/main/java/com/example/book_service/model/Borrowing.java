package com.example.book_service.model;

public class Borrowing {
    private String borrowId;
    private String bookId;
    private String bookTitle;
    private String userId;
    private String dueDate;
    private String status;

    public Borrowing() {} // Required for JSON


    public Borrowing(String borrowId, String bookId, String bookTitle, String userId, String dueDate, String status) {
        this.borrowId = borrowId;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.userId = userId;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getBorrowId() { return borrowId; }
    public void setBorrowId(String borrowId) { this.borrowId = borrowId; }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }


    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}