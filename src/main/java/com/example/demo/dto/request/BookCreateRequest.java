package com.example.demo.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.Set;

@Data
public class BookCreateRequest {
    @NotBlank
    private String title;
    @NotBlank
    private String isbn;
    private LocalDate publishedAt;
    private String description;
    @NotNull
    private Integer copiesTotal;
    @NotNull
    private Integer copiesAvailable;
    private Set<Long> authorIds;
    private Set<Long> genreIds;
}
