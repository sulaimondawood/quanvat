package com.dawood.quanvat.identity.domain.model;

import com.dawood.quanvat.identity.domain.model.enums.KycStatus;
import com.dawood.quanvat.identity.domain.model.enums.KycTier;
import com.dawood.quanvat.identity.domain.model.enums.UserStatus;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.id.uuid.UuidVersion7Strategy;

import java.time.Instant;
import java.util.UUID;

@Getter
@Table(name = "users")
@Entity
public class User {
    @Id
    @GeneratedValue
    @UuidGenerator(algorithm = UuidVersion7Strategy.class)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String email;

    private Instant emailVerifiedAt;

    @Column(unique = true, nullable = false)
    private String phoneNumber;

    private Instant phoneVerifiedAt;

    private String firstName;

    private String lastName;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private int loginFailedAttempts = 0;

    private Instant loginLockedUntil;

    private String transactionPinHash;

    @Column( nullable = false)
    private int pinFailedAttempts = 0;

    private Instant pinLockedUntil;

    private Instant pinUpdatedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status = UserStatus.ACTIVE;

    @Enumerated(EnumType.STRING)
    @Column( nullable = false)
    private KycStatus kycStatus = KycStatus.PENDING_VERIFICATION;

    @Enumerated(value = EnumType.STRING)
    private KycTier kycTier = KycTier.UNVERIFIED;

    @Column( nullable = false, updatable = false)
    @CreationTimestamp
    private Instant createdAt;

    @Column( nullable = false)
    @UpdateTimestamp
    private Instant updatedAt;

}
