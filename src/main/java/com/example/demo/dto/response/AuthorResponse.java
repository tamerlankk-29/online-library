package com.example.demo.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.util.Set;

@Data
public class AuthorResponse {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String bio;
    private Set<Long> bookIds;
}
