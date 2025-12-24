package com.example.demo.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.Set;

@Data
public class AdminUpdateRolesRequest {
    @NotEmpty
    private Set<String> roles;
}
