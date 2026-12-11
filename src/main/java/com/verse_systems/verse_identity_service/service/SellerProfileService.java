package com.verse_systems.verse_identity_service.service;

import com.verse_systems.verse_identity_service.domain.SellerProfile;
import com.verse_systems.verse_identity_service.domain.User;
import com.verse_systems.verse_identity_service.domain.enums.Role;
import com.verse_systems.verse_identity_service.dto.request.CreateSellerProfileRequest;
import com.verse_systems.verse_identity_service.dto.request.UpdateSellerProfileRequest;
import com.verse_systems.verse_identity_service.dto.response.SellerProfileResponse;
import com.verse_systems.verse_identity_service.exception.VerseConflictException;
import com.verse_systems.verse_identity_service.exception.VerseNotFoundException;
import com.verse_systems.verse_identity_service.mapper.SellerProfileMapper;
import com.verse_systems.verse_identity_service.repository.SellerProfileRepository;
import com.verse_systems.verse_identity_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class SellerProfileService {

    private final SellerProfileRepository sellerProfileRepository;
    private final UserRepository userRepository;
    private final SellerProfileMapper sellerProfileMapper;

    public SellerProfileResponse createSellerProfile(UUID userId, CreateSellerProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new VerseNotFoundException("USER_NOT_FOUND",
                        "User " + userId + " not found"));

        if (sellerProfileRepository.existsById(userId)) {
            throw new VerseConflictException("SELLER_PROFILE_ALREADY_EXISTS",
                    "User " + userId + " already has a seller profile");
        }

        SellerProfile profile = new SellerProfile();
        profile.setUser(user);
        profile.setStoreName(request.getStoreName());

        user.getRoles().add(new com.verse_systems.verse_identity_service.domain.UserRole(user, Role.SELLER));

        return sellerProfileMapper.toResponse(sellerProfileRepository.save(profile));
    }

    @Transactional(readOnly = true)
    public SellerProfileResponse getSellerProfile(UUID userId) {
        return sellerProfileMapper.toResponse(findProfileOrThrow(userId));
    }

    public SellerProfileResponse updateSellerProfile(UUID userId, UpdateSellerProfileRequest request) {
        SellerProfile profile = findProfileOrThrow(userId);
        profile.setStoreName(request.getStoreName());
        return sellerProfileMapper.toResponse(sellerProfileRepository.save(profile));
    }

    private SellerProfile findProfileOrThrow(UUID userId) {
        return sellerProfileRepository.findById(userId)
                .orElseThrow(() -> new VerseNotFoundException("SELLER_PROFILE_NOT_FOUND",
                        "Seller profile for user " + userId + " not found"));
    }
}
