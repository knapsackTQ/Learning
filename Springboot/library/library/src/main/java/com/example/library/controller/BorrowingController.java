package com.example.library.controller;

import com.example.library.entity.Borrowing;
import com.example.library.service.BorrowingService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrowings")
public class BorrowingController {

    private final BorrowingService borrowingService;

    public BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }

    @PostMapping("/{bookId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Borrowing borrowBook(@PathVariable Long bookId, Authentication authentication) {
        return borrowingService.borrowBook(bookId, authentication.getName());
    }

    @PatchMapping("/{id}/return")
    public Borrowing returnBook(@PathVariable Long id, Authentication authentication) {
        return borrowingService.returnBook(id, authentication.getName());
    }
}
