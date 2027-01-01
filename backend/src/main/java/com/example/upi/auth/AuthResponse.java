package com.example.upi.auth;

import java.time.Instant;

public record AuthResponse(
        String accessToken,
        String tokenType,
        String mobileNumber,
        boolean authenticated,
        Instant expiresAt,
        String message
) {
}
