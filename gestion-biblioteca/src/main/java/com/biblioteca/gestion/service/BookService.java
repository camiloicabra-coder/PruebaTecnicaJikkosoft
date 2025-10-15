package com.biblioteca.gestion.service;

import com.biblioteca.gestion.entity.Book;
import com.biblioteca.gestion.entity.LibraryBranch;
import com.biblioteca.gestion.exception.ResourceNotFoundException;
import com.biblioteca.gestion.repository.BookRepository;
import com.biblioteca.gestion.repository.LibraryBranchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final LibraryBranchRepository branchRepository;

    public BookService(BookRepository bookRepository, LibraryBranchRepository branchRepository) {
        this.bookRepository = bookRepository;
        this.branchRepository = branchRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Book findById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con id " + id));
    }

    @Transactional
    public Book create(Book book, Long libraryId) {
        if (libraryId != null) {
            LibraryBranch branch = branchRepository.findById(libraryId)
                    .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada con id " + libraryId));
            book.setLibrary(branch);
        }
        if (book.getAvailableCopies() == null && book.getTotalCopies() != null) {
            book.setAvailableCopies(book.getTotalCopies());
        }
        return bookRepository.save(book);
    }

    @Transactional
    public Book update(Long id, Book payload, Long libraryId) {
        Book existing = findById(id);
        existing.setTitle(payload.getTitle());
        existing.setAuthor(payload.getAuthor());
        existing.setIsbn(payload.getIsbn());
        existing.setPublishedYear(payload.getPublishedYear());
        if (payload.getTotalCopies() != null) {
            existing.setTotalCopies(payload.getTotalCopies());
            // Ensure availableCopies no greater than totalCopies
            if (existing.getAvailableCopies() == null) existing.setAvailableCopies(payload.getTotalCopies());
            else if (existing.getAvailableCopies() > payload.getTotalCopies()) existing.setAvailableCopies(payload.getTotalCopies());
        }
        if (libraryId != null) {
            LibraryBranch branch = branchRepository.findById(libraryId)
                    .orElseThrow(() -> new ResourceNotFoundException("Sede no encontrada con id " + libraryId));
            existing.setLibrary(branch);
        }
        return bookRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }
}
