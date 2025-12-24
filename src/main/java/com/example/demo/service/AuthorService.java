package com.example.demo.service;

import com.example.demo.dto.request.AuthorCreateRequest;
import com.example.demo.dto.request.AuthorUpdateRequest;
import com.example.demo.dto.response.AuthorResponse;

import java.util.List;

public interface AuthorService {
    AuthorResponse create(AuthorCreateRequest request);
    AuthorResponse update(Long id, AuthorUpdateRequest request);
    void delete(Long id);
    AuthorResponse get(Long id);
    List<AuthorResponse> list();
}
