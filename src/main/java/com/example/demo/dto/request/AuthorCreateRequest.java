package com.example.demo.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AuthorCreateRequest {
    @NotBlank
    private String name;
    private LocalDate birthDate;
    private String bio;
}
