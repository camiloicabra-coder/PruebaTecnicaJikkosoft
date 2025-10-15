package com.biblioteca.gestion.controller;

import com.biblioteca.gestion.dto.BookRequest;
import com.biblioteca.gestion.entity.Book;
import com.biblioteca.gestion.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService) { this.bookService = bookService; }

    @GetMapping
    public List<Book> list() {
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public Book get(@PathVariable Long id) {
        return bookService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody BookRequest req) {
        Book book = new Book();
        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setIsbn(req.getIsbn());
        book.setPublishedYear(req.getPublishedYear());
        book.setTotalCopies(req.getTotalCopies());
        book.setAvailableCopies(req.getTotalCopies());
        Book saved = bookService.create(book, req.getLibraryId());
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @Valid @RequestBody BookRequest req) {
        Book payload = new Book();
        payload.setTitle(req.getTitle());
        payload.setAuthor(req.getAuthor());
        payload.setIsbn(req.getIsbn());
        payload.setPublishedYear(req.getPublishedYear());
        payload.setTotalCopies(req.getTotalCopies());
        return bookService.update(id, payload, req.getLibraryId());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
