package com.example.demo.service;

import com.example.demo.dto.request.AuthorCreateRequest;
import com.example.demo.dto.request.AuthorUpdateRequest;
import com.example.demo.dto.response.AuthorResponse;
import com.example.demo.entity.Author;
import com.example.demo.mapper.AuthorMapper;
import com.example.demo.repository.AuthorRepository;
import com.example.demo.service.impl.AuthorServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

class AuthorServiceImplTest {

    @Mock private AuthorRepository authorRepository;
    @Mock private AuthorMapper authorMapper;

    @InjectMocks private AuthorServiceImpl authorService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create_shouldPersist_andReturnResponse() {
        AuthorCreateRequest req = new AuthorCreateRequest();
        req.setName("J. K. Rowling");
        req.setBirthDate(LocalDate.of(1965, 7, 31));
        req.setBio("British author");

        Mockito.when(authorRepository.save(Mockito.any(Author.class))).thenAnswer(inv -> inv.getArgument(0));
        Mockito.when(authorMapper.toResponse(Mockito.any(Author.class))).thenAnswer(inv -> {
            Author a = inv.getArgument(0);
            AuthorResponse r = new AuthorResponse();
            r.setId(1L);
            r.setName(a.getName());
            r.setBirthDate(a.getBirthDate());
            r.setBio(a.getBio());
            return r;
        });

        AuthorResponse out = authorService.create(req);
        Assertions.assertEquals("J. K. Rowling", out.getName());
    }

    @Test
    void update_shouldChangeFields() {
        Author a = Author.builder().id(10L).name("Old").bio("-").build();
        Mockito.when(authorRepository.findById(10L)).thenReturn(Optional.of(a));
        Mockito.when(authorMapper.toResponse(a)).thenAnswer(inv -> {
            AuthorResponse r = new AuthorResponse();
            r.setId(10L);
            r.setName(a.getName());
            r.setBio(a.getBio());
            return r;
        });

        AuthorUpdateRequest req = new AuthorUpdateRequest();
        req.setName("New");
        req.setBio("Bio");

        AuthorResponse out = authorService.update(10L, req);
        Assertions.assertEquals("New", out.getName());
        Assertions.assertEquals("Bio", out.getBio());
    }

    @Test
    void list_shouldReturnMapped() {
        Author a1 = Author.builder().id(1L).name("A1").build();
        Author a2 = Author.builder().id(2L).name("A2").build();
        Mockito.when(authorRepository.findAll()).thenReturn(List.of(a1, a2));
        Mockito.when(authorMapper.toResponse(a1)).thenAnswer(inv -> {
            AuthorResponse r = new AuthorResponse(); r.setId(1L); r.setName("A1"); return r; });
        Mockito.when(authorMapper.toResponse(a2)).thenAnswer(inv -> {
            AuthorResponse r = new AuthorResponse(); r.setId(2L); r.setName("A2"); return r; });

        List<AuthorResponse> out = authorService.list();
        Assertions.assertEquals(2, out.size());
    }

    @Test
    void delete_shouldCallRepository() {
        authorService.delete(5L);
        Mockito.verify(authorRepository).deleteById(5L);
    }
}
