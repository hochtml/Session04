package com.example.session04.controller;

import com.example.session04.model.dto.BorrowResponseDTO;
import com.example.session04.service.BorrowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/borrow")
public class BorrowController {
    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping("/{bookId}")
    public ResponseEntity<?> borrowBook(
            @PathVariable int bookId,
            @RequestParam String studentName) {
        try {
            BorrowResponseDTO response = borrowService.borrowBook(bookId, studentName);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            // Xử lý lỗi nghiệp vụ (404 hoặc 400)
            if (e.getMessage().contains("404")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}