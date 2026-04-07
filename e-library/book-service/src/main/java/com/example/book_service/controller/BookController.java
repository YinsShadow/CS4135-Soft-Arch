package com.example.book_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.book_service.model.Book;

@RestController 
@RequestMapping("/books")  
@CrossOrigin(origins = "http://localhost:3000")
public class BookController {

    @GetMapping
    public List<Book> getBooks() {
        return List.of(
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(2, "1984", "George Orwell", "AVAILABLE"),
            new Book(3, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE"),
            new Book(1, "1984", "George Orwell", "AVAILABLE")
        );
    }
}
