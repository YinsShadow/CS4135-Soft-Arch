package com.example.book_service.controller;

import com.example.book_service.model.Book;
import com.example.book_service.model.Borrowing;
import com.example.book_service.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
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

//         // ─── ADMIN: ADD NEW BOOK ─────────────────
//     @PostMapping
//     public ResponseEntity<String> addBook(@RequestBody Book newBook) {
//         try {
//             bookService.addBook(newBook);
//             return ResponseEntity.ok("Book added successfully");
//         } catch (IOException e) {
//             return ResponseEntity.status(500).body("Failed to add book -java");
//         }
//     }

//     // ─── ADMIN: DELETE BOOK ─────────────────
//     @DeleteMapping("/{bookId}")
//     public ResponseEntity<String> deleteBook(@PathVariable String bookId) {
//         try {
//             boolean deleted = bookService.deleteBook(bookId);
//             if (deleted) return ResponseEntity.ok("Book deleted successfully");
//             else return ResponseEntity.badRequest().body("Book not found");
//         } catch (IOException e) {
//             return ResponseEntity.status(500).body("Failed to delete book");
//         }
//     }

//     // ─── ADMIN: UPDATE QUANTITY ─────────────────
//     @PostMapping("/{bookId}/quantity")
//     public ResponseEntity<String> updateQuantity(@PathVariable String bookId, @RequestBody Map<String, Integer> request) {
//         try {
//             Integer newQuantity = request.get("quantity");
//             if (newQuantity == null) return ResponseEntity.badRequest().body("Quantity missing");

//             boolean updated = bookService.updateQuantity(bookId, newQuantity);
//             if (updated) return ResponseEntity.ok("Quantity updated successfully");
//             else return ResponseEntity.badRequest().body("Book not found");
//         } catch (IOException e) {
//             return ResponseEntity.status(500).body("Failed to update quantity");
//         }
// }
}