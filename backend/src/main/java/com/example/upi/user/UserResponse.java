package com.example.upi.user;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String fullName,
        String mobile,
        String email,
        Instant createdAt,
        Instant updatedAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(), user.getFullName(), user.getMobile(),
                user.getEmail(), user.getCreatedAt(), user.getUpdatedAt()
        );
    }
}
