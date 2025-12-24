package com.example.demo.mapper;

import com.example.demo.dto.response.GenreResponse;
import com.example.demo.entity.Book;
import com.example.demo.entity.Genre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface GenreMapper {
    @Mapping(target = "bookIds", source = "books", qualifiedByName = "booksToIds")
    GenreResponse toResponse(Genre genre);

    @Named("booksToIds")
    default Set<Long> booksToIds(Set<Book> books) {
        return books.stream().map(Book::getId).collect(Collectors.toSet());
    }
}
