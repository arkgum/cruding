package com.example.booklibrary.dto;

import java.time.LocalDate;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Author information")
public class AuthorDto {

    @Schema(description = "Author ID", example = "1")
    private Long id;

    @NotBlank(message = "First name is required")
    @Size(max = 100, message = "First name must not exceed 100 characters")
    @Schema(description = "Author's first name", example = "John", required = true)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 100, message = "Last name must not exceed 100 characters")
    @Schema(description = "Author's last name", example = "Doe", required = true)
    private String lastName;

    @Past(message = "Birth date must be in the past")
    @Schema(description = "Author's birth date", example = "1950-01-15")
    private LocalDate birthDate;

    @Size(max = 100, message = "Nationality must not exceed 100 characters")
    @Schema(description = "Author's nationality", example = "American")
    private String nationality;

    @Size(max = 1000, message = "Biography must not exceed 1000 characters")
    @Schema(description = "Author's biography", example = "Famous writer...")
    private String biography;

    @Schema(description = "List of book IDs written by this author")
    private List<Long> bookIds;
}
