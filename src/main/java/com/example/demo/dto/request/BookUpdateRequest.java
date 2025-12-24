package com.example.demo.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.util.Set;

@Data
public class BookUpdateRequest {
    private String title;
    private String isbn;
    private LocalDate publishedAt;
    private String description;
    private Integer copiesTotal;
    private Integer copiesAvailable;
    private Set<Long> authorIds;
    private Set<Long> genreIds;
}
