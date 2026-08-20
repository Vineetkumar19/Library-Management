package com.library.library_management.controller;

import com.library.library_management.dto.BookRequest;
import com.library.library_management.dto.BookResponse;
import com.library.library_management.service.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    // CREATE BOOK
    @PostMapping
    public BookResponse createBook(
           @Valid @RequestBody BookRequest request){
        return bookService.createBook(request);
    }

    // GET BOOK BY ID
    @GetMapping("/{id}")
    public BookResponse getBookbyId(@PathVariable Long id){
        return bookService.getBookById(id);
    }

    // GET ALL BOOKS
    @GetMapping
    public List<BookResponse> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Boolean available) {

        return bookService.searchBooks(title, author, available);
    }

    // SEARCH BY TITLE
    @GetMapping("/search/title")
    public List<BookResponse> searchByTitle(
            @RequestParam String title) {

        return bookService.searchByTitle(title);
    }

    // SEARCH BY AUTHOR
    @GetMapping("/search/author")
    public List<BookResponse> searchByAuthor(
            @RequestParam String author) {

        return bookService.searchByAuthor(author);
    }

    // FILTER BY AVAILABILITY
    @GetMapping("/search/available")
    public List<BookResponse> filterByAvailability(
            @RequestParam Boolean available) {

        return bookService.filterByAvailability(available);
    }

}
