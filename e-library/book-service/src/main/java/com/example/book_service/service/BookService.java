package com.example.book_service.service;

import com.example.book_service.model.Book;
import com.example.book_service.model.Borrowing;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final String BOOKS_FILE = "books.json";
    private final String BORROWINGS_FILE = "borrowings.json";
    private final ObjectMapper mapper = new ObjectMapper();

    public BookService() throws IOException {
        File booksFile = new File(BOOKS_FILE);
        if (!booksFile.exists()) {
            List<Book> initialBooks = List.of(
                    new Book("CS101", "Intro to Algorithms", "Thomas Cormen", "AVAILABLE", 3),
                    new Book("MATH202", "Calculus II", "James Stewart", "UNAVAILABLE", 0),
                    new Book("ENG301", "Creative Writing", "Stephen King", "AVAILABLE", 1)
            );
            mapper.writeValue(booksFile, initialBooks);
        }
    }

    public List<Book> getAllBooks() throws IOException {
        File file = new File(BOOKS_FILE);
        if (!file.exists()) return new ArrayList<>();
        return mapper.readValue(file, new TypeReference<List<Book>>() {});
    }

    public List<Borrowing> getBorrowings() throws IOException {
        File file = new File(BORROWINGS_FILE);
        if (!file.exists()) return new ArrayList<>();
        return mapper.readValue(file, new TypeReference<List<Borrowing>>() {});
    }

    public List<Borrowing> getMyBorrowings(String userId) throws IOException {
        return getBorrowings().stream()
                .filter(b -> b.getUserId() != null && b.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    public void saveBooks(List<Book> books) throws IOException {
        mapper.writeValue(new File(BOOKS_FILE), books);
    }

    public void saveBorrowings(List<Borrowing> borrowings) throws IOException {
        mapper.writeValue(new File(BORROWINGS_FILE), borrowings);
    }

    public String borrowBook(String userId, String bookId) throws IOException {
        List<Borrowing> borrowings = getBorrowings();

        boolean alreadyBorrowed = borrowings.stream()
                .anyMatch(b -> b.getUserId() != null
                        && b.getUserId().equals(userId)
                        && b.getBookId().equals(bookId)
                        && "ACTIVE".equals(b.getStatus()));

        if (alreadyBorrowed) {
            return "You have already borrowed a copy of this book.";
        }

        List<Book> books = getAllBooks();
        Book targetBook = null;

        for (Book b : books) {
            if (b.getBookId().equals(bookId)) {
                targetBook = b;
                break;
            }
        }

        if (targetBook == null) return "Book not found";
        if (!"AVAILABLE".equals(targetBook.getAvailabilityStatus()) || targetBook.getNumberOfBooks() < 1) {
            return "No copies available right now.";
        }

        targetBook.setNumberOfBooks(targetBook.getNumberOfBooks() - 1);
        targetBook.setAvailabilityStatus("BORROWED");
        if (targetBook.getNumberOfBooks() == 0) {
            targetBook.setAvailabilityStatus("UNAVAILABLE");
        }

        saveBooks(books);

        String borrowId = UUID.randomUUID().toString().substring(0, 8);
        borrowings.add(new Borrowing(borrowId, bookId, targetBook.getTitle(), userId, "2026-05-15", "ACTIVE"));
        saveBorrowings(borrowings);

        return "Success";
    }

    public String returnBook(String userId, String borrowId) throws IOException {
        List<Borrowing> borrowings = getBorrowings();
        Borrowing targetBorrow = null;

        for (Borrowing b : borrowings) {
            if (b.getBorrowId().equals(borrowId) && b.getUserId().equals(userId) && "ACTIVE".equals(b.getStatus())) {
                targetBorrow = b;
                b.setStatus("RETURNED");
                break;
            }
        }

        if (targetBorrow == null) return "Borrowing record not found";
        saveBorrowings(borrowings);

        List<Book> books = getAllBooks();
        for (Book b : books) {
            if (b.getBookId().equals(targetBorrow.getBookId())) {
                b.setNumberOfBooks(b.getNumberOfBooks() + 1);
                b.setAvailabilityStatus("AVAILABLE");
                break;
            }
        }
        saveBooks(books);

        return "Success";
    }

        // ─── ADMIN: ADD BOOK ─────────────────
    public void addBook(Book newBook) throws IOException {
        List<Book> books = getAllBooks();
        books.add(newBook);
        saveBooks(books);
    }

     // ─── ADMIN: DELETE BOOK ───────────────
    public boolean deleteBook(String bookId) throws IOException {
        List<Book> books = getAllBooks();
        boolean removed = books.removeIf(b -> b.getBookId().equals(bookId));
        saveBooks(books);
        return removed;
    }

        // ─── ADMIN: UPDATE QUANTITY ──────────
    public boolean updateQuantity(String bookId, int newQuantity) throws IOException {
        List<Book> books = getAllBooks();
        for (Book b : books) {
            if (b.getBookId().equals(bookId)) {
                b.setNumberOfBooks(newQuantity);
                b.setAvailabilityStatus(newQuantity > 0 ? "AVAILABLE" : "UNAVAILABLE");
                saveBooks(books);
                return true;
            }
        }
        return false;
    }
}