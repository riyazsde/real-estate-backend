package com.estatestay.estatestay.service;

import com.estatestay.estatestay.dto.RegisterRequest;
import com.estatestay.estatestay.dto.UserResponse;
import com.estatestay.estatestay.entity.User;
import com.estatestay.estatestay.enums.UserRole;
import com.estatestay.estatestay.repository.UserRepository;

import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {
        String normalizedEmail = request.email().toLowerCase(Locale.ROOT);
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already found");

        }
        User user = new User();
        user.setFirstName(request.firstName().trim());
        user.setLastName((request.lastName().trim()));
        user.setEmail(normalizedEmail);
        user.setPhone(request.phone().trim());

        // Never save a plain-text password.
        user.setPassword(passwordEncoder.encode(request.password()));
        
        // Public registrations always receive USER role.
        user.setRole(UserRole.USER);
        User savedUser = userRepository.save(user);
        return new UserResponse(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getPhone(),
                savedUser.getRole(),
                savedUser.getCreatedAt());
    }
}
