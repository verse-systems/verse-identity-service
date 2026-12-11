package com.verse_systems.verse_identity_service.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record SellerProfileResponse(
        UUID userId,
        String storeName,
        boolean verified,
        LocalDateTime createdOn
) {
}
