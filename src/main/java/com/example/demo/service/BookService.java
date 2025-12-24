package com.example.demo.service;

import com.example.demo.dto.request.BookCreateRequest;
import com.example.demo.dto.request.BookUpdateRequest;
import com.example.demo.dto.response.BookResponse;

import java.util.List;

public interface BookService {
    BookResponse create(BookCreateRequest request);
    BookResponse update(Long id, BookUpdateRequest request);
    void delete(Long id);
    BookResponse get(Long id);
    List<BookResponse> list();
}
