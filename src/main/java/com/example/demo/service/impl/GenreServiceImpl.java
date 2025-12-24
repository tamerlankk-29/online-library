package com.example.demo.service.impl;

import com.example.demo.dto.request.GenreCreateRequest;
import com.example.demo.dto.request.GenreUpdateRequest;
import com.example.demo.dto.response.GenreResponse;
import com.example.demo.entity.Genre;
import com.example.demo.mapper.GenreMapper;
import com.example.demo.repository.GenreRepository;
import com.example.demo.service.GenreService;
import jakarta.transaction.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreServiceImpl implements GenreService {
    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    public GenreServiceImpl(GenreRepository genreRepository, GenreMapper genreMapper) {
        this.genreRepository = genreRepository;
        this.genreMapper = genreMapper;
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public GenreResponse create(GenreCreateRequest request) {
        Genre g = Genre.builder().name(request.getName()).build();
        genreRepository.save(g);
        return genreMapper.toResponse(g);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public GenreResponse update(Long id, GenreUpdateRequest request) {
        Genre g = genreRepository.findById(id).orElseThrow();
        if (request.getName() != null) g.setName(request.getName());
        return genreMapper.toResponse(g);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public void delete(Long id) {
        genreRepository.deleteById(id);
    }

    @Override
    @Transactional
    public GenreResponse get(Long id) {
        return genreMapper.toResponse(genreRepository.findById(id).orElseThrow());
    }

    @Override
    @Transactional
    public List<GenreResponse> list() {
        return genreRepository.findAll().stream().map(genreMapper::toResponse).toList();
    }
}
