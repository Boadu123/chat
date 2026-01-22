package com.example.chat.model.DTO.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateUserRequestDTO(
        @NotBlank String firstName,
        @NotBlank String lastName
) {}
