package com.verse_systems.verse_identity_service.dto.request;

import com.verse_systems.verse_identity_service.domain.enums.Role;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddRoleRequest {

    @NotNull(message = "Role is required")
    private Role role;
}
