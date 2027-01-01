package com.example.upi.user;

import com.example.upi.common.DuplicateResourceException;
import com.example.upi.common.ResourceNotFoundException;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public UserResponse getById(UUID userId) {
        return UserResponse.from(findUser(userId));
    }

    @Transactional(readOnly = true)
    public UserResponse getByMobile(String mobile) {
        User user = userRepository.findByMobile(mobile)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return UserResponse.from(user);
    }

    public UserResponse create(String fullName, String mobile, String email) {
        if (userRepository.existsByMobile(mobile)) {
            throw new DuplicateResourceException("A user with this mobile number already exists");
        }
        if (email != null && !email.isBlank() && userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("A user with this email already exists");
        }
        User user = userRepository.save(new User(fullName, mobile, normalizeEmail(email)));
        return UserResponse.from(user);
    }

    public UserResponse updateProfile(UUID userId, UpdateProfileRequest request) {
        User user = findUser(userId);
        String email = normalizeEmail(request.email());
        if (email != null && !email.equalsIgnoreCase(user.getEmail())
                && userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("A user with this email already exists");
        }
        user.updateProfile(request.fullName().trim(), email);
        return UserResponse.from(userRepository.save(user));
    }

    private User findUser(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
    }

    private String normalizeEmail(String email) {
        return email == null || email.isBlank() ? null : email.trim().toLowerCase();
    }
}
