package com.verse_systems.verse_identity_service.controller;

import com.verse_systems.verse_identity_service.dto.request.CreateSellerProfileRequest;
import com.verse_systems.verse_identity_service.dto.request.UpdateSellerProfileRequest;
import com.verse_systems.verse_identity_service.dto.response.SellerProfileResponse;
import com.verse_systems.verse_identity_service.service.SellerProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/seller-profiles")
@RequiredArgsConstructor
@Tag(name = "Seller Profiles", description = "Seller profile management")
@SecurityRequirement(name = "Bearer")
public class SellerProfileController {

    private final SellerProfileService sellerProfileService;

    @PostMapping
    @Operation(summary = "Create a seller profile for the authenticated user")
    public ResponseEntity<SellerProfileResponse> createSellerProfile(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateSellerProfileRequest request) {

        UUID userId = UUID.fromString(jwt.getSubject());
        SellerProfileResponse profile = sellerProfileService.createSellerProfile(userId, request);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{userId}")
                .buildAndExpand(profile.userId())
                .toUri();
        return ResponseEntity.created(location).body(profile);
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Get a seller profile by user ID")
    public SellerProfileResponse getSellerProfile(@PathVariable UUID userId) {
        return sellerProfileService.getSellerProfile(userId);
    }

    @PatchMapping("/{userId}")
    @Operation(summary = "Update a seller profile (own profile only)")
    @PreAuthorize("hasRole('ADMIN') or authentication.principal.subject == #userId.toString()")
    public SellerProfileResponse updateSellerProfile(
            @PathVariable UUID userId,
            @Valid @RequestBody UpdateSellerProfileRequest request) {
        return sellerProfileService.updateSellerProfile(userId, request);
    }
}
