package com.example.demo.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AuthorUpdateRequest {
    private String name;
    private LocalDate birthDate;
    private String bio;
}
