package com.verse_systems.verse_identity_service.service;

import com.verse_systems.verse_identity_service.domain.User;
import com.verse_systems.verse_identity_service.domain.UserRole;
import com.verse_systems.verse_identity_service.domain.enums.Role;
import com.verse_systems.verse_identity_service.dto.request.RegisterRequest;
import com.verse_systems.verse_identity_service.dto.response.UserResponse;
import com.verse_systems.verse_identity_service.exception.VerseConflictException;
import com.verse_systems.verse_identity_service.exception.VerseNotFoundException;
import com.verse_systems.verse_identity_service.mapper.UserMapper;
import com.verse_systems.verse_identity_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public UserResponse registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new VerseConflictException("USER_ALREADY_EXISTS",
                    "A user with email " + request.getEmail() + " already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        UserRole buyerRole = new UserRole(user, Role.BUYER);
        user.getRoles().add(buyerRole);

        return userMapper.toResponse(userRepository.save(user));
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        return userMapper.toResponse(findUserOrThrow(id));
    }

    public UserResponse addRole(UUID userId, Role role) {
        User user = findUserOrThrow(userId);

        boolean alreadyAssigned = user.getRoles().stream()
                .anyMatch(r -> r.getRole() == role);
        if (alreadyAssigned) {
            throw new VerseConflictException("ROLE_ALREADY_ASSIGNED",
                    "User already has role " + role.name());
        }

        user.getRoles().add(new UserRole(user, role));
        return userMapper.toResponse(userRepository.save(user));
    }

    public void removeRole(UUID userId, Role role) {
        User user = findUserOrThrow(userId);

        boolean removed = user.getRoles().removeIf(r -> r.getRole() == role);
        if (!removed) {
            throw new VerseNotFoundException("ROLE_NOT_FOUND",
                    "User does not have role " + role.name());
        }

        userRepository.save(user);
    }

    private User findUserOrThrow(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new VerseNotFoundException("USER_NOT_FOUND",
                        "User " + id + " not found"));
    }
}
