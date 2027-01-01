package com.training.library_api.dto;

import jakarta.validation.constraints.*;

public record BookRequest
        (
            @NotBlank(message = "Title is required")
            String title,
            @NotBlank(message = "Author is Required")
            String author,
            @NotBlank(message = "isbn is Required")
            @Pattern(regexp = "^[0-9-]{10,17}$", message = "Isbn must be 10 to 17 digits or hyphen")
            String isbn,
            @NotNull(message = "PublishedYear is Required")
            @Min(value = 1450 , message = "PublishedYear can not be Earlier than 1420")
            @Max(value = 2100 , message = "PublishedYear can not be Later than 2100")
            Integer publishedYear,
            @NotNull(message = "AvailableCopies is Required")
            @Min(value = 0 , message = "AvailableCopies can not be negative")
            Integer availableCopies
        )
{}
