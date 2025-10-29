package com.example.booklibrary.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.booklibrary.dto.BookCreateDto;
import com.example.booklibrary.dto.BookDto;
import com.example.booklibrary.entity.Author;
import com.example.booklibrary.entity.Book;
import com.example.booklibrary.exception.DuplicateResourceException;
import com.example.booklibrary.exception.ResourceNotFoundException;
import com.example.booklibrary.mapper.BookMapper;
import com.example.booklibrary.repository.AuthorRepository;
import com.example.booklibrary.repository.BookRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    public List<BookDto> getAllBooks() {
        log.debug("Fetching all books");
        List<Book> books = bookRepository.findAll();
        return bookMapper.toDtoList(books);
    }

    public BookDto getBookById(Long id) {
        log.debug("Fetching book with id: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return bookMapper.toDto(book);
    }

    public List<BookDto> getBooksByAuthorId(Long authorId) {
        log.debug("Fetching books by author id: {}", authorId);
        if (!authorRepository.existsById(authorId)) {
            throw new ResourceNotFoundException("Author not found with id: " + authorId);
        }
        List<Book> books = bookRepository.findByAuthorId(authorId);
        return bookMapper.toDtoList(books);
    }

    public List<BookDto> searchBooksByTitle(String title) {
        log.debug("Searching books by title: {}", title);
        List<Book> books = bookRepository.findByTitleContainingIgnoreCase(title);
        return bookMapper.toDtoList(books);
    }

    public List<BookDto> getBooksByGenre(String genre) {
        log.debug("Fetching books by genre: {}", genre);
        List<Book> books = bookRepository.findByGenre(genre);
        return bookMapper.toDtoList(books);
    }

    public BookDto getBookByIsbn(String isbn) {
        log.debug("Fetching book by ISBN: {}", isbn);
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ISBN: " + isbn));
        return bookMapper.toDto(book);
    }

    @Transactional
    public BookDto createBook(BookCreateDto bookCreateDto) {
        log.debug("Creating new book: {}", bookCreateDto.getTitle());

        if (bookCreateDto.getIsbn() != null && bookRepository.existsByIsbn(bookCreateDto.getIsbn())) {
            throw new DuplicateResourceException("Book already exists with ISBN: " + bookCreateDto.getIsbn());
        }

        Author author = authorRepository.findById(bookCreateDto.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Author not found with id: " + bookCreateDto.getAuthorId()));

        Book book = bookMapper.toEntity(bookCreateDto);
        book.setAuthor(author);

        Book savedBook = bookRepository.save(book);
        log.info("Book created successfully with id: {}", savedBook.getId());
        return bookMapper.toDto(savedBook);
    }

    @Transactional
    public BookDto updateBook(Long id, BookCreateDto bookCreateDto) {
        log.debug("Updating book with id: {}", id);

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        if (bookCreateDto.getIsbn() != null &&
                !bookCreateDto.getIsbn().equals(book.getIsbn()) &&
                bookRepository.existsByIsbn(bookCreateDto.getIsbn())) {
            throw new DuplicateResourceException("Book already exists with ISBN: " + bookCreateDto.getIsbn());
        }

        Author author = authorRepository.findById(bookCreateDto.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Author not found with id: " + bookCreateDto.getAuthorId()));

        bookMapper.updateEntity(bookCreateDto, book);
        book.setAuthor(author);

        Book updatedBook = bookRepository.save(book);
        log.info("Book updated successfully with id: {}", updatedBook.getId());
        return bookMapper.toDto(updatedBook);
    }

    @Transactional
    public void deleteBook(Long id) {
        log.debug("Deleting book with id: {}", id);

        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }

        bookRepository.deleteById(id);
        log.info("Book deleted successfully with id: {}", id);
    }
}
