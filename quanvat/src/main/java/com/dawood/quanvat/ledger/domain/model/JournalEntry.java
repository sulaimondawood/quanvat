package com.dawood.quanvat.ledger.domain.model;

import com.dawood.quanvat.ledger.domain.model.enums.EntryType;
import com.dawood.quanvat.ledger.domain.model.enums.JournalEntryStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.id.uuid.UuidVersion7Strategy;

import java.time.Instant;
import java.util.UUID;

@Table(name = "journal_entries")
@Entity
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class JournalEntry {
    @Id
    @GeneratedValue
    @UuidGenerator(algorithm = UuidVersion7Strategy.class)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String reference;

    private String description;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private EntryType entryType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JournalEntryStatus status = JournalEntryStatus.POSTED;

    @Column(nullable = false)
    private UUID correlationId;

    @Column(unique = true, length = 128)
    private String idempotencyKey;

    private UUID reversesEntryId;

    private Instant postedAt;

    @Column(name = "created_by", nullable = false, length = 64)
    private String createdBy;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private Instant createdAt;
}
