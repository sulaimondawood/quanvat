package com.dawood.quanvat.ledger.domain.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.id.uuid.UuidVersion7Strategy;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Table(name = "journal_entries")
@Entity
public class JournalEntry {
    @Id
    @GeneratedValue
    @UuidGenerator(algorithm = UuidVersion7Strategy.class)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String reference;

    private String description;

//    private

    @OneToMany(mappedBy = "journalEntry")
    private List<JournalEntryLines> entryLines;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private Instant createdAt;
}
