package com.dawood.quanvat.ledger.domain.model;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.id.uuid.UuidVersion7Strategy;

import java.time.Instant;
import java.util.UUID;

@Table(name = "journal_entry_lines")
@Entity
@NoArgsConstructor
public class JournalEntryLines {
    @Id
    @GeneratedValue
    @UuidGenerator(algorithm = UuidVersion7Strategy.class)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "journal_entry_id", nullable = false)
    private JournalEntry journalEntry;

    @ManyToOne
    @JoinColumn(name = "ledger_account_id")
    private LedgerAccount ledgerAccount;

    @Column(nullable = false, length = 3)
    private String currencyCode;

    @Column(nullable = false)
    private Long debit = 0L;

    @Column(nullable = false)
    private Long credit = 0L;

    private Long balanceAfter;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private Instant createdAt;
}
