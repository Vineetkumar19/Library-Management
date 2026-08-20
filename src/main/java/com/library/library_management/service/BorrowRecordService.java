package com.library.library_management.service;

import com.library.library_management.dto.BorrowRecordRequest;
import com.library.library_management.dto.BorrowRecordResponse;
import com.library.library_management.entity.Book;
import com.library.library_management.entity.BorrowRecord;
import com.library.library_management.entity.Member;
import com.library.library_management.exception.*;
import com.library.library_management.repository.BookRepository;
import com.library.library_management.repository.BorrowRecordRepository;
import com.library.library_management.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowRecordService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public BorrowRecordService(
            BorrowRecordRepository borrowRecordRepository,
            BookRepository bookRepository,
            MemberRepository memberRepository) {

        this.borrowRecordRepository = borrowRecordRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    // BORROW BOOK
    @Transactional
    public BorrowRecordResponse borrowBook(BorrowRecordRequest request) {

        // Find book
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found"));

        // Find member
        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found"));

        // Check availability
        if (!book.getAvailable()) {
            throw new BookUnavailableException("Book is not available");
        }

        // Create borrow record
        BorrowRecord borrowRecord = new BorrowRecord(
                book,
                member,
                LocalDate.now(),
                null
        );

        // Mark book unavailable
        book.setAvailable(false);

        // Save book
        bookRepository.save(book);

        // Save borrow record
        BorrowRecord savedRecord =
                borrowRecordRepository.save(borrowRecord);

        // Return response
        return new BorrowRecordResponse(
                savedRecord.getId(),
                savedRecord.getBook().getId(),
                savedRecord.getMember().getId(),
                savedRecord.getBorrowDate(),
                savedRecord.getReturnDate()
        );
    }



    // RETURN BOOK
    @Transactional
    public BorrowRecordResponse returnBook(Long borrowRecordId) {

        BorrowRecord borrowRecord = borrowRecordRepository.findById(borrowRecordId)
                .orElseThrow(() ->
                        new BorrowRecordNotFoundException("Borrow record not found"));

        if (borrowRecord.getReturnDate() != null) {
            throw new BookAlreadyReturnedException("Book has already been returned");
        }

        borrowRecord.setReturnDate(LocalDate.now());

        Book book = borrowRecord.getBook();
        book.setAvailable(true);

        bookRepository.save(book);

        BorrowRecord savedRecord =
                borrowRecordRepository.save(borrowRecord);

        return new BorrowRecordResponse(
                savedRecord.getId(),
                savedRecord.getBook().getId(),
                savedRecord.getMember().getId(),
                savedRecord.getBorrowDate(),
                savedRecord.getReturnDate()
        );
    }


    // GET BORROW HISTORY BY MEMBER
    public List<BorrowRecordResponse> getBorrowHistoryByMember(Long memberId) {

        return borrowRecordRepository.findByMemberId(memberId)
                .stream()
                .map(record -> new BorrowRecordResponse(
                        record.getId(),
                        record.getBook().getId(),
                        record.getMember().getId(),
                        record.getBorrowDate(),
                        record.getReturnDate()
                ))
                .toList();
    }


    // GET BORROW HISTORY BY BOOK
    public List<BorrowRecordResponse> getBorrowHistoryByBook(Long bookId) {

        return borrowRecordRepository.findByBookId(bookId)
                .stream()
                .map(record -> new BorrowRecordResponse(
                        record.getId(),
                        record.getBook().getId(),
                        record.getMember().getId(),
                        record.getBorrowDate(),
                        record.getReturnDate()
                ))
                .toList();
    }
}
