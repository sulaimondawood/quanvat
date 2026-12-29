package com.dawood.quanvat.wallet.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.Objects;

@Table(name = "currencies")
@Entity
@Getter
public class Currency {

    @Id
    @Column(length = 3)
    private String code;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String symbol;

    @Column(nullable = false)
    private int decimalPlaces = 2;

    @Column(nullable = false)
    private boolean active = true;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private Instant createdAt;

    public Currency(String code, String name, String symbol, int decimalPlaces) {
        String normalizedCode = Objects.requireNonNull(code, "code is required").trim().toUpperCase();
        if (normalizedCode.isBlank()) {
            throw new IllegalArgumentException("code must not be blank");
        }
        if (decimalPlaces < 0 || decimalPlaces > 8) {
            throw new IllegalArgumentException("decimalPlaces must be between 0 and 8");
        }
        this.code = normalizedCode;
        this.name = Objects.requireNonNull(name, "name is required").trim().toUpperCase();
        this.symbol = symbol;
        this.decimalPlaces = decimalPlaces;
    }

    public void deactivate() {
        this.active = false;
    }
}
