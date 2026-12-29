package com.dawood.quanvat.ledger.domain.model;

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
    @Column(name = "ledger_account_id")
    private List<LedgerAccount> ledgerAccounts;

    @Column(nullable = false)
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
