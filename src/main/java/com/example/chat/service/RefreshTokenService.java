package com.example.chat.service;

import com.example.chat.model.entities.RefreshToken;
import com.example.chat.model.entities.User;
import com.example.chat.repository.RefreshTokenRepository;
import com.example.chat.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    /**
     * Duration (in milliseconds) after which a refresh token expires.
     * Loaded from application properties: jwt.refresh-expiration-ms
     */
    @Value("${jwt.refresh-expiration-ms}")
    private Long refreshTokenDurationMs;

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository, UserRepository userRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
    }

    /**
     * Finds a refresh token by its token string.
     *
     * @param token the refresh token string
     * @return an Optional containing the RefreshToken if found, or empty if not found
     */
    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    /**
     * Creates a new refresh token for a user identified by their email.
     * The token will have a randomly generated UUID string and an expiration time
     * based on the configured refreshTokenDurationMs.
     *
     * @param email the email of the user for whom the refresh token is created
     * @return the saved RefreshToken object
     * @throws RuntimeException if no user is found with the given email
     */
    public RefreshToken createRefreshToken(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiresAt(LocalDateTime.now().plus(refreshTokenDurationMs, ChronoUnit.MILLIS))
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    /**
     * Verifies if a given refresh token has expired.
     * If expired, the token is deleted from the database and an exception is thrown.
     *
     * @param token the refresh token to verify
     * @return the same RefreshToken if it is still valid
     * @throws RuntimeException if the token has expired
     */
    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiresAt().isBefore(LocalDateTime.now())) {
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token was expired. Please make a new signin request");
        }
        return token;
    }

    /**
     * Deletes all refresh tokens associated with a given user ID.
     *
     * @param userId the UUID of the user whose tokens should be deleted
     */
    @Transactional
    public void deleteByUserId(UUID userId) {
        userRepository.findById(userId).ifPresent(refreshTokenRepository::deleteByUser);
    }

    /**
     * Deletes a specific refresh token from the database.
     *
     * @param token the RefreshToken object to delete
     */
    @Transactional
    public void delete(RefreshToken token) {
        refreshTokenRepository.delete(token);
    }
}