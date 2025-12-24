package com.example.demo.mapper;

import com.example.demo.dto.response.BookResponse;
import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import com.example.demo.entity.Genre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface BookMapper {
    @Mapping(target = "authorIds", source = "authors", qualifiedByName = "authorsToIds")
    @Mapping(target = "genreIds", source = "genres", qualifiedByName = "genresToIds")
    BookResponse toResponse(Book book);

    @Named("authorsToIds")
    default Set<Long> authorsToIds(Set<Author> authors) {
        return authors.stream().map(Author::getId).collect(Collectors.toSet());
    }

    @Named("genresToIds")
    default Set<Long> genresToIds(Set<Genre> genres) {
        return genres.stream().map(Genre::getId).collect(Collectors.toSet());
    }
}
