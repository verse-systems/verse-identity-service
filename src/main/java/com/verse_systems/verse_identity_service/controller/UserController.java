package com.verse_systems.verse_identity_service.controller;

import com.verse_systems.verse_identity_service.dto.request.AddRoleRequest;
import com.verse_systems.verse_identity_service.dto.response.UserResponse;
import com.verse_systems.verse_identity_service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "User management")
@SecurityRequirement(name = "Bearer")
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    @Operation(summary = "Get a user by ID")
    @PreAuthorize("hasRole('ADMIN') or authentication.principal.subject == #id.toString()")
    public UserResponse getUser(@PathVariable UUID id) {
        return userService.getUserById(id);
    }

    @PostMapping("/{id}/roles")
    @Operation(summary = "Add a role to a user (admin only)")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse addRole(@PathVariable UUID id, @Valid @RequestBody AddRoleRequest request) {
        return userService.addRole(id, request.getRole());
    }

    @DeleteMapping("/{id}/roles/{role}")
    @Operation(summary = "Remove a role from a user (admin only)")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> removeRole(
            @PathVariable UUID id,
            @PathVariable String role) {
        userService.removeRole(id, com.verse_systems.verse_identity_service.domain.enums.Role.valueOf(role.toUpperCase()));
        return ResponseEntity.noContent().build();
    }
}
