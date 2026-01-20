package com.example.chat.controller;

import com.example.chat.model.DTO.request.CreateUserRequestDTO;
import com.example.chat.model.DTO.request.LoginRequestDTO;
import com.example.chat.model.DTO.response.LoginResponseDTO;
import com.example.chat.model.DTO.response.UserResponse;
import com.example.chat.model.DTO.response.StandardApiResponse;
import com.example.chat.service.Interface.IAuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final IAuthService authService;

    public AuthController(IAuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<StandardApiResponse<UserResponse>> register(@Valid @RequestBody CreateUserRequestDTO request) {
        UserResponse data = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(StandardApiResponse.success(data, "User registered successfully", HttpStatus.CREATED.value()));
    }

    @PostMapping("/login")
    public ResponseEntity<StandardApiResponse<LoginResponseDTO>> login(@Valid @RequestBody LoginRequestDTO request) {
        LoginResponseDTO data = authService.login(request);
        return ResponseEntity.ok(StandardApiResponse.success(data, "Login successful", HttpStatus.OK.value()));
    }
}
