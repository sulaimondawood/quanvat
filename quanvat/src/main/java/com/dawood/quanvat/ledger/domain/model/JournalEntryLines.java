package com.dawood.quanvat.ledger.domain.model;

import com.dawood.quanvat.ledger.domain.model.enums.EntrySide;
import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.id.uuid.UuidVersion7Strategy;

import java.util.UUID;

@Table(name = "journal_entry_lines")
@Entity
public class JournalEntryLines {
    @Id
    @GeneratedValue
    @UuidGenerator(algorithm = UuidVersion7Strategy.class)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private EntrySide entrySide;

    private

}
