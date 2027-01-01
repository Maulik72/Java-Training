package com.training.library_api.repository;

import com.training.library_api.model.Book;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookRepository {
    private final Map<Long, Book> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookRepository() {
        // Seed sample books so GET /api/books has data immediately
        saveNew("Effective Java", "Joshua Bloch", "978-0134685991", 2018, 4);
        saveNew("Clean Code", "Robert C. Martin", "978-0132350884", 2008, 3);
    }

    public Book saveNew(String title, String author, String isbn, int year, int copies) {
        Long id = idGenerator.getAndIncrement();
        Book book = new Book(id, title, author, isbn, year, copies);
        store.put(id, book);
        return book;
    }

    public Book update(Book book) {
        store.put(book.id(), book);
        return book;
    }

    public List<Book> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(Book::id))
                .toList();
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public boolean existsByIsbn(String isbn) {
        return store.values().stream().anyMatch(b -> b.isbn().equalsIgnoreCase(isbn));
    }

    public boolean existsByIsbnAndIdNot(String isbn, Long excludedId) {
        return store.values().stream()
                .anyMatch(b -> b.isbn().equalsIgnoreCase(isbn) && !b.id().equals(excludedId));
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}