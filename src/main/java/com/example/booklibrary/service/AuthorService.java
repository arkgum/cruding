package com.example.booklibrary.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.booklibrary.dto.AuthorCreateDto;
import com.example.booklibrary.dto.AuthorDto;
import com.example.booklibrary.entity.Author;
import com.example.booklibrary.exception.ResourceNotFoundException;
import com.example.booklibrary.mapper.AuthorMapper;
import com.example.booklibrary.repository.AuthorRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public List<AuthorDto> getAllAuthors() {
        log.debug("Fetching all authors");
        List<Author> authors = authorRepository.findAll();
        return authorMapper.toDtoList(authors);
    }

    public AuthorDto getAuthorById(Long id) {
        log.debug("Fetching author with id: {}", id);
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        return authorMapper.toDto(author);
    }

    public List<AuthorDto> searchAuthorsByLastName(String lastName) {
        log.debug("Searching authors by last name: {}", lastName);
        List<Author> authors = authorRepository.findByLastNameContainingIgnoreCase(lastName);
        return authorMapper.toDtoList(authors);
    }

    public List<AuthorDto> getAuthorsByNationality(String nationality) {
        log.debug("Fetching authors by nationality: {}", nationality);
        List<Author> authors = authorRepository.findByNationality(nationality);
        return authorMapper.toDtoList(authors);
    }

    @Transactional
    public AuthorDto createAuthor(AuthorCreateDto authorCreateDto) {
        log.debug("Creating new author: {} {}", authorCreateDto.getFirstName(), authorCreateDto.getLastName());

        Author author = authorMapper.toEntity(authorCreateDto);
        Author savedAuthor = authorRepository.save(author);
        log.info("Author created successfully with id: {}", savedAuthor.getId());
        return authorMapper.toDto(savedAuthor);
    }

    @Transactional
    public AuthorDto updateAuthor(Long id, AuthorCreateDto authorCreateDto) {
        log.debug("Updating author with id: {}", id);

        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));

        authorMapper.updateEntity(authorCreateDto, author);
        Author updatedAuthor = authorRepository.save(author);
        log.info("Author updated successfully with id: {}", updatedAuthor.getId());
        return authorMapper.toDto(updatedAuthor);
    }

    @Transactional
    public void deleteAuthor(Long id) {
        log.debug("Deleting author with id: {}", id);

        if (!authorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Author not found with id: " + id);
        }

        authorRepository.deleteById(id);
        log.info("Author deleted successfully with id: {}", id);
    }
}
