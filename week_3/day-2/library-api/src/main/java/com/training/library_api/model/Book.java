package com.training.library_api.model;

public record Book (
        Long id,
        String title,
        String author,
        String isbn,
        int publishedYear,
        int availableCopies
)
{}
