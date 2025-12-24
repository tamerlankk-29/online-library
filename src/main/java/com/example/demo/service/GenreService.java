package com.example.demo.service;

import com.example.demo.dto.request.GenreCreateRequest;
import com.example.demo.dto.request.GenreUpdateRequest;
import com.example.demo.dto.response.GenreResponse;

import java.util.List;

public interface GenreService {
    GenreResponse create(GenreCreateRequest request);
    GenreResponse update(Long id, GenreUpdateRequest request);
    void delete(Long id);
    GenreResponse get(Long id);
    List<GenreResponse> list();
}
