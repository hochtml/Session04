package com.example.session04.controller;

import com.example.session04.model.dto.BookRequest;
import com.example.session04.model.entity.Book;
import com.example.session04.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return new ResponseEntity<>(bookService.findAllBooks(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody BookRequest bookRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(bookRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        Book book = bookService.findBookById(id);
        if(book != null) {
            return new ResponseEntity<>(book, HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Book not found", HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint 1: Tìm kiếm theo tên
    // GET /api/v1/books/search?title=java
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestParam String title) {
        return ResponseEntity.ok(bookService.searchByTitle(title));
    }

    // Endpoint 2: Lấy sách giá cao hơn trung bình
    // GET /api/v1/books/premium
    @GetMapping("/premium")
    public ResponseEntity<List<Book>> getAboveAverageBooks() {
        return ResponseEntity.ok(bookService.getPremiumBooks());
    }

    // Endpoint 3: Thống kê số lượng sách của mỗi tác giả
    // GET /api/v1/books/stats/by-author
    @GetMapping("/stats/by-author")
    public ResponseEntity<List<Map<String, Object>>> getAuthorStatistics() {
        return ResponseEntity.ok(bookService.getAuthorStats());
    }
}