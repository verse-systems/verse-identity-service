package com.verse_systems.verse_identity_service.mapper;

import com.verse_systems.verse_identity_service.domain.User;
import com.verse_systems.verse_identity_service.domain.UserRole;
import com.verse_systems.verse_identity_service.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "status", expression = "java(user.getStatus().name())")
    @Mapping(target = "roles", expression = "java(mapRoles(user.getRoles()))")
    UserResponse toResponse(User user);

    default Set<String> mapRoles(Set<UserRole> roles) {
        return roles.stream()
                .map(r -> r.getRole().name())
                .collect(Collectors.toSet());
    }
}
