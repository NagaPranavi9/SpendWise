package com.example.upi.auth;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class AuthService {

    // Demo-only OTP. Replace with an SMS/OTP provider before any real deployment.
    private static final String DEMO_OTP = "123456";

    public AuthResponse login(DemoLoginRequest request) {
        if (!DEMO_OTP.equals(request.otp())) {
            throw new InvalidOtpException("The OTP is incorrect. For the demo, use 123456.");
        }

        Instant expiresAt = Instant.now().plus(12, ChronoUnit.HOURS);
        String demoToken = UUID.randomUUID().toString();

        return new AuthResponse(
                demoToken,
                "Bearer",
                request.mobileNumber(),
                true,
                expiresAt,
                "Demo login successful"
        );
    }

    public static class InvalidOtpException extends RuntimeException {
        public InvalidOtpException(String message) {
            super(message);
        }
    }
}
