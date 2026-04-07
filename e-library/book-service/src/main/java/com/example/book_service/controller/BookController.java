package com.example.book_service.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.book_service.model.Book;
import com.example.book_service.model.Borrowing;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class BookController {

    // Mock Database
    private List<Book> bookCatalogue = new ArrayList<>(List.of(
            new Book("CS101", "Intro to Algorithms", "Thomas Cormen", "AVAILABLE", 3),
            new Book("MATH202", "Calculus II", "James Stewart", "BORROWED", 0),
            new Book("ENG301", "Creative Writing", "Stephen King", "AVAILABLE", 1)
    ));

    private List<Borrowing> userBorrowings = new ArrayList<>(List.of(
            new Borrowing("b2", "MATH202", "2026-04-10", "ACTIVE")
    ));

    // ==========================================
    // BOOK CATALOGUE ENDPOINTS
    // ==========================================

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookCatalogue);
    }

    // ==========================================
    // BORROWING ENDPOINTS
    // ==========================================

    @GetMapping("/borrow/me")
    public ResponseEntity<List<Borrowing>> getMyBorrowings() {
        return ResponseEntity.ok(userBorrowings);
    }

    @PostMapping("/borrow/{bookId}")
    public ResponseEntity<String> borrowBook(@PathVariable String bookId) {
        for (Book book : bookCatalogue) {
            if (book.getBookId().equals(bookId)) {
                if (!"AVAILABLE".equals(book.getAvailabilityStatus()) || book.getNumberOfBooks() < 1) {
                    return ResponseEntity.badRequest().body("Book is already checked out.");
                }

                // Update book status
                if (book.getNumberOfBooks() > 0){
                    book.setNumberOfBooks(book.getNumberOfBooks() - 1);
                    book.setAvailabilityStatus("BORROWED");
                } else {
                    return ResponseEntity.badRequest().body("Book is already checked out.");
                }

                // Create new borrowing record
                String newBorrowId = UUID.randomUUID().toString().substring(0, 8);
                userBorrowings.add(new Borrowing(newBorrowId, bookId, "2026-05-15", "ACTIVE"));

                return ResponseEntity.ok("Book borrowed successfully");
            }
        }
        return ResponseEntity.badRequest().body("Book not found.");
    }

    @PostMapping("/borrow/{borrowId}/return")
    public ResponseEntity<String> returnBook(@PathVariable String borrowId) {
        for (Borrowing b : userBorrowings) {
            if (b.getBorrowId().equals(borrowId) && "ACTIVE".equals(b.getStatus())) {
                b.setStatus("RETURNED");

                // Make the book available again
                for (Book book : bookCatalogue) {
                    if (book.getBookId().equals(b.getBookId())) {
                        book.setNumberOfBooks(book.getNumberOfBooks() + 1);
                        book.setAvailabilityStatus("AVAILABLE");
                        break;
                    }
                }
                return ResponseEntity.ok("Book returned successfully");
            }
        }
        return ResponseEntity.badRequest().body("Borrowing record not found or already returned");
    }
}