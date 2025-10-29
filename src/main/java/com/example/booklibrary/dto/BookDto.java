package com.example.booklibrary.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Book information")
public class BookDto {

    @Schema(description = "Book ID", example = "1")
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    @Schema(description = "Book title", example = "The Great Gatsby", required = true)
    private String title;

    @Pattern(regexp = "^(\\d{10}|\\d{13})$", message = "ISBN must be 10 or 13 digits")
    @Schema(description = "ISBN number", example = "9780743273565")
    private String isbn;

    @PastOrPresent(message = "Publication date must be in the past or present")
    @Schema(description = "Publication date", example = "1925-04-10")
    private LocalDate publicationDate;

    @Size(max = 100, message = "Genre must not exceed 100 characters")
    @Schema(description = "Book genre", example = "Fiction")
    private String genre;

    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    @Schema(description = "Book description", example = "A classic novel...")
    private String description;

    @Positive(message = "Page count must be positive")
    @Schema(description = "Number of pages", example = "180")
    private Integer pageCount;

    @NotNull(message = "Author ID is required")
    @Schema(description = "Author ID", example = "1", required = true)
    private Long authorId;
}
