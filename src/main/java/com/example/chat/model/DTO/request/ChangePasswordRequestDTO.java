package com.example.chat.model.DTO.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordRequestDTO(
        @NotBlank String oldPassword,
        @NotBlank @Size(min = 8) String newPassword
) {}
