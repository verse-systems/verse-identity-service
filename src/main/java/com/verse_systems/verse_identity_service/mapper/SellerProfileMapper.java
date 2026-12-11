package com.verse_systems.verse_identity_service.mapper;

import com.verse_systems.verse_identity_service.domain.SellerProfile;
import com.verse_systems.verse_identity_service.dto.response.SellerProfileResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SellerProfileMapper {

    SellerProfileResponse toResponse(SellerProfile sellerProfile);
}
