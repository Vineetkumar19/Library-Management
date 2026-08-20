package com.library.library_management.dto;

import java.time.LocalDate;

public class BorrowRecordResponse {

    private Long id;

    private Long bookId;

    private Long memberId;

    private LocalDate borrowDate;

    private LocalDate returnDate;

    public BorrowRecordResponse(
            Long id,
            Long bookId,
            Long memberId,
            LocalDate borrowDate,
            LocalDate returnDate) {

        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public Long getId() {
        return id;
    }

    public Long getBookId() {
        return bookId;
    }

    public Long getMemberId() {
        return memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }
}