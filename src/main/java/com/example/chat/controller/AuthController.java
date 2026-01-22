package com.example.chat.controller;

import com.example.chat.model.DTO.request.*;
import com.example.chat.model.DTO.response.LoginResponseDTO;
import com.example.chat.model.DTO.response.RefreshTokenResponse;
import com.example.chat.model.DTO.response.UserResponse;
import com.example.chat.model.DTO.response.StandardApiResponse;
import com.example.chat.service.Interface.IAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication", description = "Endpoints for User Registration and Login")
public class AuthController {

    private final IAuthService authService;

    public AuthController(IAuthService authService) {
        this.authService = authService;
    }

    @Operation(summary = "Register a new user", description = "Creates a user account and returns a success message.")
    @PostMapping("/register")
    public ResponseEntity<StandardApiResponse<UserResponse>> register(@Valid @RequestBody CreateUserRequestDTO request) {
        UserResponse data = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(StandardApiResponse.success(data, "User registered successfully", HttpStatus.CREATED.value()));
    }

    @Operation(summary = "Login a user", description = "Provides an access and Refresh Token that the user can use")
    @PostMapping("/login")
    public ResponseEntity<StandardApiResponse<LoginResponseDTO>> login(@Valid @RequestBody LoginRequestDTO request) {
        LoginResponseDTO data = authService.login(request);
        return ResponseEntity.ok(StandardApiResponse.success(data, "Login successful", HttpStatus.OK.value()));
    }

    @Operation(summary = "generate new access and refresh token", description = "Help generate a new access and refresh token")
    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponse> refresh(@RequestBody CreateRefreshTokenRequest request) {
        return ResponseEntity.ok(authService.refreshToken(request));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody CreateRefreshTokenRequest request) {
        authService.logout(request.token());
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Forgot Password", description = "Initiates password reset by sending an OTP to the user's email")
    @PostMapping("/forgot-password")
    public ResponseEntity<StandardApiResponse<Void>> forgotPassword(@Valid @RequestBody ForgotPasswordRequestDTO request) {
        authService.forgotPassword(request.email());
        return ResponseEntity.ok(StandardApiResponse.success(null, "If an account exists, an OTP has been sent.", 200));
    }

    @Operation(summary = "Reset Password", description = "Verifies OTP and updates the user's password")
    @PostMapping("/reset-password")
    public ResponseEntity<StandardApiResponse<Void>> resetPassword(@Valid @RequestBody ResetPasswordRequestDTO request) {
        authService.resetPassword(request.email(), request.otp(), request.newPassword());
        return ResponseEntity.ok(StandardApiResponse.success(null, "Password successfully reset. You may now login.", 200));
    }
}
