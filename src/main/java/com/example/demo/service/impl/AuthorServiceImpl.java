package com.example.demo.service.impl;

import com.example.demo.dto.request.AuthorCreateRequest;
import com.example.demo.dto.request.AuthorUpdateRequest;
import com.example.demo.dto.response.AuthorResponse;
import com.example.demo.entity.Author;
import com.example.demo.mapper.AuthorMapper;
import com.example.demo.repository.AuthorRepository;
import com.example.demo.service.AuthorService;
import jakarta.transaction.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    public AuthorServiceImpl(AuthorRepository authorRepository, AuthorMapper authorMapper) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public AuthorResponse create(AuthorCreateRequest request) {
        Author a = Author.builder()
                .name(request.getName())
                .birthDate(request.getBirthDate())
                .bio(request.getBio())
                .build();
        authorRepository.save(a);
        return authorMapper.toResponse(a);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public AuthorResponse update(Long id, AuthorUpdateRequest request) {
        Author a = authorRepository.findById(id).orElseThrow();
        if (request.getName() != null) a.setName(request.getName());
        if (request.getBirthDate() != null) a.setBirthDate(request.getBirthDate());
        if (request.getBio() != null) a.setBio(request.getBio());
        return authorMapper.toResponse(a);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    @Transactional
    public void delete(Long id) {
        authorRepository.deleteById(id);
    }

    @Override
    @Transactional
    public AuthorResponse get(Long id) {
        return authorMapper.toResponse(authorRepository.findById(id).orElseThrow());
    }

    @Override
    @Transactional
    public List<AuthorResponse> list() {
        return authorRepository.findAll().stream().map(authorMapper::toResponse).toList();
    }
}
