package com.example.booklibrary.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.booklibrary.dto.AuthorCreateDto;
import com.example.booklibrary.dto.AuthorDto;
import com.example.booklibrary.service.AuthorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
@Tag(name = "Authors", description = "Author management APIs")
public class AuthorController {

    private final AuthorService authorService;

    @Operation(summary = "Get all authors", description = "Retrieve a list of all authors")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthorDto.class)))
    })
    @GetMapping
    public ResponseEntity<List<AuthorDto>> getAllAuthors() {
        List<AuthorDto> authors = authorService.getAllAuthors();
        return ResponseEntity.ok(authors);
    }

    @Operation(summary = "Get author by ID", description = "Retrieve a specific author by their ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Author found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthorDto.class))),
            @ApiResponse(responseCode = "404", description = "Author not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AuthorDto> getAuthorById(
            @Parameter(description = "Author ID", required = true) @PathVariable Long id) {
        AuthorDto author = authorService.getAuthorById(id);
        return ResponseEntity.ok(author);
    }

    @Operation(summary = "Search authors by last name", description = "Search authors by their last name (case insensitive)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
    })
    @GetMapping("/search")
    public ResponseEntity<List<AuthorDto>> searchAuthorsByLastName(
            @Parameter(description = "Last name to search", required = true) @RequestParam String lastName) {
        List<AuthorDto> authors = authorService.searchAuthorsByLastName(lastName);
        return ResponseEntity.ok(authors);
    }

    @Operation(summary = "Get authors by nationality", description = "Retrieve authors by their nationality")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
    })
    @GetMapping("/nationality/{nationality}")
    public ResponseEntity<List<AuthorDto>> getAuthorsByNationality(
            @Parameter(description = "Nationality", required = true) @PathVariable String nationality) {
        List<AuthorDto> authors = authorService.getAuthorsByNationality(nationality);
        return ResponseEntity.ok(authors);
    }

    @Operation(summary = "Create a new author", description = "Create a new author in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Author created successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthorDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "409", description = "Author already exists")
    })
    @PostMapping
    public ResponseEntity<AuthorDto> createAuthor(
            @Parameter(description = "Author creation data", required = true) @Valid @RequestBody AuthorCreateDto authorCreateDto) {
        AuthorDto createdAuthor = authorService.createAuthor(authorCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAuthor);
    }

    @Operation(summary = "Update an author", description = "Update an existing author by their ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Author updated successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthorDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Author not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<AuthorDto> updateAuthor(
            @Parameter(description = "Author ID", required = true) @PathVariable Long id,
            @Parameter(description = "Author update data", required = true) @Valid @RequestBody AuthorCreateDto authorCreateDto) {
        AuthorDto updatedAuthor = authorService.updateAuthor(id, authorCreateDto);
        return ResponseEntity.ok(updatedAuthor);
    }

    @Operation(summary = "Delete an author", description = "Delete an author by their ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Author deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Author not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(
            @Parameter(description = "Author ID", required = true) @PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}
