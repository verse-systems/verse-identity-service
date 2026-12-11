package com.verse_systems.verse_identity_service.dto.response;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String email,
        String status,
        boolean emailVerified,
        Set<String> roles,
        LocalDateTime createdOn
) {
}
