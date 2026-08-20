package com.library.library_management.controller;

import com.library.library_management.dto.BorrowRecordRequest;
import com.library.library_management.dto.BorrowRecordResponse;
import com.library.library_management.service.BorrowRecordService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrow-records")
public class BorrowRecordController {

    private final BorrowRecordService borrowRecordService;

    public BorrowRecordController(
            BorrowRecordService borrowRecordService) {

        this.borrowRecordService = borrowRecordService;
    }

    // BORROW BOOK
    @PostMapping
    public BorrowRecordResponse borrowBook(
            @Valid @RequestBody BorrowRecordRequest request) {

        return borrowRecordService.borrowBook(request);
    }

    // RETURN BOOK
    @PostMapping("/{id}/return")
    public BorrowRecordResponse returnBook(
            @PathVariable Long id) {

        return borrowRecordService.returnBook(id);
    }



    // GET BORROW HISTORY BY MEMBER
    @GetMapping("/member/{memberId}")
    public List<BorrowRecordResponse> getBorrowHistoryByMember(
            @PathVariable Long memberId) {

        return borrowRecordService.getBorrowHistoryByMember(memberId);
    }

    // GET BORROW HISTORY BY BOOK
    @GetMapping("/book/{bookId}")
    public List<BorrowRecordResponse> getBorrowHistoryByBook(
            @PathVariable Long bookId) {

        return borrowRecordService.getBorrowHistoryByBook(bookId);
    }
}
