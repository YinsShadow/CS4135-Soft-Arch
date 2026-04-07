package com.example.book_service.model;

public class Borrowing {
    private String borrowId;
    private String bookId;
    private String userId;
    private String dueDate;
    private String status;

    public Borrowing() {}
    public Borrowing(String borrowId, String bookId, String userId, String dueDate, String status) {
        this.borrowId = borrowId;
        this.bookId = bookId;
        this.userId = userId;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getBorrowId() { return borrowId; }
    public void setBorrowId(String borrowId) { this.borrowId = borrowId; }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}