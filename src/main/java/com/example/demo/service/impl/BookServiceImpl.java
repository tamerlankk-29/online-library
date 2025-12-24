package com.example.demo.service.impl;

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
import com.example.demo.service.BookService;
import jakarta.transaction.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;
    private final BookMapper bookMapper;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository, GenreRepository genreRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.genreRepository = genreRepository;
        this.bookMapper = bookMapper;
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public BookResponse create(BookCreateRequest request) {
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new IllegalArgumentException("ISBN already exists");
        }
        Book b = new Book();
        b.setTitle(request.getTitle());
        b.setIsbn(request.getIsbn());
        b.setPublishedAt(request.getPublishedAt());
        b.setDescription(request.getDescription());
        b.setCopiesTotal(request.getCopiesTotal());
        b.setCopiesAvailable(request.getCopiesAvailable());
        if (request.getAuthorIds() != null) {
            Set<Author> authors = new HashSet<>(authorRepository.findAllById(request.getAuthorIds()));
            b.setAuthors(authors);
        }
        if (request.getGenreIds() != null) {
            Set<Genre> genres = new HashSet<>(genreRepository.findAllById(request.getGenreIds()));
            b.setGenres(genres);
        }
        bookRepository.save(b);
        return bookMapper.toResponse(b);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public BookResponse update(Long id, BookUpdateRequest request) {
        Book b = bookRepository.findById(id).orElseThrow();
        if (request.getTitle() != null) b.setTitle(request.getTitle());
        if (request.getIsbn() != null) {
            if (!request.getIsbn().equals(b.getIsbn()) && bookRepository.existsByIsbn(request.getIsbn()))
                throw new IllegalArgumentException("ISBN already exists");
            b.setIsbn(request.getIsbn());
        }
        if (request.getPublishedAt() != null) b.setPublishedAt(request.getPublishedAt());
        if (request.getDescription() != null) b.setDescription(request.getDescription());
        if (request.getCopiesTotal() != null) b.setCopiesTotal(request.getCopiesTotal());
        if (request.getCopiesAvailable() != null) b.setCopiesAvailable(request.getCopiesAvailable());
        if (request.getAuthorIds() != null) b.setAuthors(new HashSet<>(authorRepository.findAllById(request.getAuthorIds())));
        if (request.getGenreIds() != null) b.setGenres(new HashSet<>(genreRepository.findAllById(request.getGenreIds())));
        return bookMapper.toResponse(b);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    @Transactional
    public BookResponse get(Long id) {
        return bookMapper.toResponse(bookRepository.findById(id).orElseThrow());
    }

    @Override
    @Transactional
    public List<BookResponse> list() {
        return bookRepository.findAll().stream().map(bookMapper::toResponse).toList();
    }
}
