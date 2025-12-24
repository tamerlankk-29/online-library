package com.example.demo.service;

import com.example.demo.dto.request.GenreCreateRequest;
import com.example.demo.dto.request.GenreUpdateRequest;
import com.example.demo.dto.response.GenreResponse;
import com.example.demo.entity.Genre;
import com.example.demo.mapper.GenreMapper;
import com.example.demo.repository.GenreRepository;
import com.example.demo.service.impl.GenreServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

class GenreServiceImplTest {

    @Mock private GenreRepository genreRepository;
    @Mock private GenreMapper genreMapper;

    @InjectMocks private GenreServiceImpl genreService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create_shouldPersist_andReturnResponse() {
        GenreCreateRequest req = new GenreCreateRequest();
        req.setName("Fantasy");

        Mockito.when(genreRepository.save(Mockito.any(Genre.class))).thenAnswer(inv -> inv.getArgument(0));
        Mockito.when(genreMapper.toResponse(Mockito.any(Genre.class))).thenAnswer(inv -> {
            Genre g = inv.getArgument(0);
            GenreResponse r = new GenreResponse();
            r.setId(1L);
            r.setName(g.getName());
            return r;
        });

        GenreResponse out = genreService.create(req);
        Assertions.assertEquals("Fantasy", out.getName());
    }

    @Test
    void update_shouldChangeName() {
        Genre g = Genre.builder().id(3L).name("Old").build();
        Mockito.when(genreRepository.findById(3L)).thenReturn(Optional.of(g));
        Mockito.when(genreMapper.toResponse(g)).thenAnswer(inv -> {
            GenreResponse r = new GenreResponse();
            r.setId(3L);
            r.setName(g.getName());
            return r;
        });

        GenreUpdateRequest req = new GenreUpdateRequest();
        req.setName("New");
        GenreResponse out = genreService.update(3L, req);
        Assertions.assertEquals("New", out.getName());
    }

    @Test
    void list_shouldReturnMapped() {
        Genre g1 = Genre.builder().id(1L).name("A").build();
        Genre g2 = Genre.builder().id(2L).name("B").build();
        Mockito.when(genreRepository.findAll()).thenReturn(List.of(g1, g2));
        Mockito.when(genreMapper.toResponse(g1)).thenAnswer(inv -> { GenreResponse r = new GenreResponse(); r.setId(1L); r.setName("A"); return r;});
        Mockito.when(genreMapper.toResponse(g2)).thenAnswer(inv -> { GenreResponse r = new GenreResponse(); r.setId(2L); r.setName("B"); return r;});

        List<GenreResponse> out = genreService.list();
        Assertions.assertEquals(2, out.size());
    }
}
