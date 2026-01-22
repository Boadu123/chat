package com.example.chat.controller;

import com.example.chat.model.DTO.request.ChangeEmailRequestDTO;
import com.example.chat.model.DTO.request.ChangePasswordRequestDTO;
import com.example.chat.model.DTO.request.UpdateUserRequestDTO;
import com.example.chat.model.DTO.response.StandardApiResponse;
import com.example.chat.model.DTO.response.UserResponse;
import com.example.chat.security.CustomUserDetails;
import com.example.chat.service.Interface.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "User Management", description = "Endpoints for profile and account settings")
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    @Operation(summary = "Get current user profile", description = "Retrieve details of the logged-in user")
    public ResponseEntity<StandardApiResponse<UserResponse>> getMe(
            @AuthenticationPrincipal CustomUserDetails currentUser) {

        UserResponse data = userService.getUserProfile(currentUser.getUserUuid());
        return ResponseEntity.ok(StandardApiResponse.success(data, "Profile retrieved successfully", 200));
    }

    @PatchMapping("/me")
    @Operation(summary = "Update profile", description = "Update first and last name")
    public ResponseEntity<StandardApiResponse<UserResponse>> updateProfile(
            @AuthenticationPrincipal CustomUserDetails currentUser,
            @Valid @RequestBody UpdateUserRequestDTO request) {

        UserResponse data = userService.updateProfile(currentUser.getUserUuid(), request);
        return ResponseEntity.ok(StandardApiResponse.success(data, "Profile updated", 200));
    }

    @PatchMapping("/me/change-password")
    public ResponseEntity<StandardApiResponse<Void>> changePassword(
            @AuthenticationPrincipal CustomUserDetails currentUser,
            @Valid @RequestBody ChangePasswordRequestDTO request) {

        userService.changePassword(currentUser.getUserUuid(), request);
        return ResponseEntity.ok(StandardApiResponse.success(null, "Password changed successfully", 200));
    }

    @PatchMapping("/me/change-email")
    public ResponseEntity<StandardApiResponse<Void>> changeEmail(
            @AuthenticationPrincipal CustomUserDetails currentUser,
            @Valid @RequestBody ChangeEmailRequestDTO request) {

        userService.changeEmail(currentUser.getUserUuid(), request);
        return ResponseEntity.ok(StandardApiResponse.success(null, "Email updated. Please log in again.", 200));
    }
}
