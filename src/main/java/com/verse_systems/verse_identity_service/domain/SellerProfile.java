package com.verse_systems.verse_identity_service.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "seller_profiles")
public class SellerProfile extends AuditableEntity {

    @Id
    @Column(name = "user_id", columnDefinition = "CHAR(36)", updatable = false, nullable = false)
    private UUID userId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "store_name", nullable = false, length = 255)
    private String storeName;

    @Column(nullable = false)
    private boolean verified = false;
}
