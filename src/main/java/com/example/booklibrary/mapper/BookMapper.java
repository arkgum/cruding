package com.example.booklibrary.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import com.example.booklibrary.dto.BookCreateDto;
import com.example.booklibrary.dto.BookDto;
import com.example.booklibrary.entity.Author;
import com.example.booklibrary.entity.Book;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BookMapper {

    @Mapping(target = "authorId", source = "author.id")
    BookDto toDto(Book book);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    Book toEntity(BookCreateDto bookCreateDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    void updateEntity(BookCreateDto bookCreateDto, @MappingTarget Book book);

    List<BookDto> toDtoList(List<Book> books);

    default Long mapAuthorToId(Author author) {
        return author != null ? author.getId() : null;
    }
}
