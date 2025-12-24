package com.example.demo.service;

import com.example.demo.dto.request.BookCreateRequest;
import com.example.demo.dto.request.BookUpdateRequest;
import com.example.demo.dto.response.BookResponse;
import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import com.example.demo.entity.Genre;
import com.example.demo.mapper.BookMapper;
import com.example.demo.repository.AuthorRepository;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.GenreRepository;
import com.example.demo.service.impl.BookServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

class BookServiceImplTest {

    @Mock private BookRepository bookRepository;
    @Mock private AuthorRepository authorRepository;
    @Mock private GenreRepository genreRepository;
    @Mock private BookMapper bookMapper;

    @InjectMocks private BookServiceImpl bookService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create_shouldPersist_withRelations() {
        BookCreateRequest req = new BookCreateRequest();
        req.setTitle("Clean Code");
        req.setIsbn("9780132350884");
        req.setPublishedAt(LocalDate.of(2008, 8, 1));
        req.setCopiesTotal(5);
        req.setCopiesAvailable(5);
        req.setAuthorIds(Set.of(1L));
        req.setGenreIds(Set.of(2L));

        Mockito.when(bookRepository.existsByIsbn("9780132350884")).thenReturn(false);
        Mockito.when(authorRepository.findAllById(Set.of(1L))).thenReturn(List.of(Author.builder().id(1L).build()));
        Mockito.when(genreRepository.findAllById(Set.of(2L))).thenReturn(List.of(Genre.builder().id(2L).build()));
        Mockito.when(bookRepository.save(Mockito.any(Book.class))).thenAnswer(inv -> inv.getArgument(0));
        Mockito.when(bookMapper.toResponse(Mockito.any(Book.class))).thenAnswer(inv -> {
            Book b = inv.getArgument(0);
            BookResponse r = new BookResponse();
            r.setId(1L);
            r.setTitle(b.getTitle());
            r.setIsbn(b.getIsbn());
            r.setCopiesTotal(b.getCopiesTotal());
            r.setCopiesAvailable(b.getCopiesAvailable());
            return r;
        });

        BookResponse out = bookService.create(req);
        Assertions.assertEquals("Clean Code", out.getTitle());
        Mockito.verify(bookRepository).save(Mockito.any(Book.class));
    }

    @Test
    void update_shouldThrow_whenDuplicateIsbn() {
        Book existing = new Book();
        existing.setId(10L);
        existing.setIsbn("OLD");
        Mockito.when(bookRepository.findById(10L)).thenReturn(java.util.Optional.of(existing));

        BookUpdateRequest req = new BookUpdateRequest();
        req.setIsbn("NEW");
        Mockito.when(bookRepository.existsByIsbn("NEW")).thenReturn(true);

        Assertions.assertThrows(IllegalArgumentException.class, () -> bookService.update(10L, req));
    }
}
