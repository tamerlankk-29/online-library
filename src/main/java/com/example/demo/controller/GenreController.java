package com.example.demo.controller;

import com.example.demo.dto.request.GenreCreateRequest;
import com.example.demo.dto.request.GenreUpdateRequest;
import com.example.demo.dto.response.GenreResponse;
import com.example.demo.service.GenreService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreController {
    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public ResponseEntity<List<GenreResponse>> list() {
        return ResponseEntity.ok(genreService.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenreResponse> get(@PathVariable Long id) {
        return ResponseEntity.ok(genreService.get(id));
    }

    @PostMapping
    public ResponseEntity<GenreResponse> create(@Valid @RequestBody GenreCreateRequest request) {
        return ResponseEntity.ok(genreService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GenreResponse> update(@PathVariable Long id, @Valid @RequestBody GenreUpdateRequest request) {
        return ResponseEntity.ok(genreService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        genreService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
