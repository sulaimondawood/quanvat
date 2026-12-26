package com.dawood.quanvat.ledger.domain.model;

import com.dawood.quanvat.ledger.domain.model.enums.EntrySide;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.id.uuid.UuidVersion7Strategy;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Table(name = "journal_entry_lines")
@Entity
public class JournalEntryLines {
    @Id
    @GeneratedValue
    @UuidGenerator(algorithm = UuidVersion7Strategy.class)
    private UUID id;

    @ManyToOne
    private JournalEntry journalEntry;

    @ManyToOne
    private List<LedgerAccount> accounts;

    @Enumerated(EnumType.STRING)
    private EntrySide entrySide;

    @Column(nullable = false)
    private String currencyCode;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private Instant createdAt;
}
