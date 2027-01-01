package com.training.library_api.service;

import com.training.library_api.dto.BookRequest;
import com.training.library_api.exception.BookNotFoundException;
import com.training.library_api.exception.DuplicateIsbnException;
import com.training.library_api.model.Book;
import com.training.library_api.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book createBook(BookRequest req) {
        if (repository.existsByIsbn(req.isbn())) {
            throw new DuplicateIsbnException(req.isbn());
        }
        return repository.saveNew(
                req.title().trim(),
                req.author().trim(),
                req.isbn().trim(),
                req.publishedYear(),
                req.availableCopies()
        );
    }

    public List<Book> getAllBooks(Integer year) {
        if (year == null) {
            return repository.findAll();
        }
        if (year < 1450 || year > 2100) {
            throw new IllegalArgumentException("Filter 'year' must be between 1450 and 2100");
        }
        return repository.findAll().stream()
                .filter(book -> book.publishedYear() == year)
                .toList();
    }

    public Book getBookById(Long id) {
        validatePositiveId(id);
        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book updateBook(Long id, BookRequest req) {
        validatePositiveId(id);
        if (repository.findById(id).isEmpty()) {
            throw new BookNotFoundException(id);
        }
        if (repository.existsByIsbnAndIdNot(req.isbn(), id)) {
            throw new DuplicateIsbnException(req.isbn());
        }
        Book updated = new Book(
                id,
                req.title().trim(),
                req.author().trim(),
                req.isbn().trim(),
                req.publishedYear(),
                req.availableCopies()
        );
        return repository.update(updated);
    }

    public void deleteBook(Long id) {
        validatePositiveId(id);
        if (!repository.deleteById(id)) {
            throw new BookNotFoundException(id);
        }
    }

    private void validatePositiveId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Book ID must be a positive number");
        }
    }
}