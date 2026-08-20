package com.library.library_management.service;

import com.library.library_management.dto.BookRequest;
import com.library.library_management.dto.BookResponse;
import com.library.library_management.entity.Book;
import com.library.library_management.exception.BookNotFoundException;
import com.library.library_management.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    //CONSTRUCTOR INJECTION
    public final BookRepository bookRepository;

    public BookService(BookRepository  bookRepository){
        this.bookRepository = bookRepository;
    }

    // CREATE BOOK
    public BookResponse createBook(BookRequest request){

        Book book = new Book(
                request.getTitle(),
                request.getAuthor(),
                true
        );

        Book savedBook = bookRepository.save(book);

        return new BookResponse(
                savedBook.getId(),
                savedBook.getTitle(),
                savedBook.getAuthor(),
                savedBook.getAvailable()
        );
    }

    // GET BOOK BY ID
    public BookResponse getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found"));

        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getAvailable()
        );

    }


    // GET ALL BOOKS
    public List<BookResponse> searchBooks(
            String title,
            String author,
            Boolean available) {

        List<Book> books;

        if (title != null && !title.isBlank()) {

            books = bookRepository
                    .findByTitleContainingIgnoreCase(title);

        } else if (author != null && !author.isBlank()) {

            books = bookRepository
                    .findByAuthorContainingIgnoreCase(author);

        } else if (available != null) {

            books = bookRepository
                    .findByAvailable(available);

        } else {

            books = bookRepository.findAll();
        }

        return books.stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getAvailable()
                ))
                .toList();
    }


    // SEARCH BOOKS BY TITLE
    public List<BookResponse> searchByTitle(String title) {

        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getAvailable()
                ))
                .toList();
    }


    // SEARCH BOOKS BY AUTHOR
    public List<BookResponse> searchByAuthor(String author) {

        return bookRepository.findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getAvailable()
                ))
                .toList();
    }


    // FILTER BOOKS BY AVAILABILITY
    public List<BookResponse> filterByAvailability(Boolean available) {

        return bookRepository.findByAvailable(available)
                .stream()
                .map(book -> new BookResponse(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getAvailable()
                ))
                .toList();
    }
}
