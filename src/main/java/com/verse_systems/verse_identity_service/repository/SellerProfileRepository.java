package com.verse_systems.verse_identity_service.repository;

import com.verse_systems.verse_identity_service.domain.SellerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SellerProfileRepository extends JpaRepository<SellerProfile, UUID> {
}
