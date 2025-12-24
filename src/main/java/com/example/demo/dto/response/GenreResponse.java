package com.example.demo.dto.response;

import lombok.Data;

import java.util.Set;

@Data
public class GenreResponse {
    private Long id;
    private String name;
    private Set<Long> bookIds;
}
