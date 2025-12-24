package com.example.demo.mapper;

import com.example.demo.dto.response.AuthorResponse;
import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    @Mapping(target = "bookIds", source = "books", qualifiedByName = "booksToIds")
    AuthorResponse toResponse(Author author);

    @Named("booksToIds")
    default Set<Long> booksToIds(Set<Book> books) {
        return books.stream().map(Book::getId).collect(Collectors.toSet());
    }
}
