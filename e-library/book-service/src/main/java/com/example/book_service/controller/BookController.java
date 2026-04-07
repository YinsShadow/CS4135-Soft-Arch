package com.example.book_service.controller;

import com.example.book_service.model.Book;
import com.example.book_service.model.Borrowing;
import com.example.book_service.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() throws Exception {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/borrow/me")
    public ResponseEntity<List<Borrowing>> getMyBorrowings(@RequestParam String userId) throws Exception {
        return ResponseEntity.ok(bookService.getMyBorrowings(userId));
    }

    @PostMapping("/borrow")
    public ResponseEntity<String> borrowBook(@RequestBody Map<String, String> request) throws Exception {
        String userId = request.get("userId");
        String bookId = request.get("bookId");

        String result = bookService.borrowBook(userId, bookId);
        if ("Success".equals(result)) {
            return ResponseEntity.ok("Book borrowed successfully");
        }
        return ResponseEntity.badRequest().body(result);
    }

    @PostMapping("/borrow/return")
    public ResponseEntity<String> returnBook(@RequestBody Map<String, String> request) throws Exception {
        String userId = request.get("userId");
        String borrowId = request.get("borrowId");

        String result = bookService.returnBook(userId, borrowId);
        if ("Success".equals(result)) {
            return ResponseEntity.ok("Book returned successfully");
        }
        return ResponseEntity.badRequest().body(result);
    }
}