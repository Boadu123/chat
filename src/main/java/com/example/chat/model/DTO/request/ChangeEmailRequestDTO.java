package com.example.chat.model.DTO.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ChangeEmailRequestDTO(
        @NotBlank @Email String newEmail,
        @NotBlank String password
) {}