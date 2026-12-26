package com.dawood.quanvat.ledger.domain.model;

import com.dawood.quanvat.ledger.domain.model.enums.AccountType;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.id.uuid.UuidVersion7Strategy;

import java.util.UUID;

@Table(name = "ledger_accounts")
@Entity
@Getter
public class LedgerAccount {
    @Id
    @GeneratedValue
    @UuidGenerator(algorithm = UuidVersion7Strategy.class)
    private UUID id;

    private String code;

    private String name;

    @Enumerated(value = EnumType.STRING)
    private AccountType accountType;



}
