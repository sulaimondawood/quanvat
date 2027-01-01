create table if not exists users (
    id uuid primary key default gen_random_uuid(),
    email varchar(255) not null unique,
    email_verified_at timestamptz,
    phone varchar(20) unique,
    phone_verified_at timestamptz,
    first_name varchar(100),
    last_name varchar(100),
    password_hash varchar(255) not null,
    login_failed_attempts integer not null default 0,
    login_locked_until timestamptz,
    transaction_pin_hash varchar(255),
    pin_failed_attempts integer not null default 0,
    pin_locked_until timestamptz,
    pin_updated_at timestamptz,
    status varchar(20) not null default 'ACTIVE',
    kyc_status varchar(20) not null default 'PENDING_VERIFICATION',
    kyc_tier varchar(20) not null default 'UNVERIFIED',
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now()
);

create table if not exists currencies(
    code varchar(3) primary key,
    name varchar(255) not null unique ,
    symbol varchar(100) not null,
    decimal_places integer not null default 2,
    active boolean not null default true,
    created_at timestamptz not null default now()
);

create table if not exists wallets(
    id uuid primary key,
    user_id uuid not null references users(id),
    currency_code varchar(3) not null references currencies(code),
    available_balance bigint not null default 0,
    held_balance bigint not null default 0,
    version integer not null default 1,
    status varchar(20)  not null default 'ACTIVE',
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),

    constraint uq_wallets_user_currency unique(user_id, currency_code)
);

create table if not exists ledger_accounts(
    id uuid primary key,
    code varchar(64) not null unique,
    name varchar(255) not null,
    account_type varchar(20) not null,
    currency_code varchar(3) not null references currencies(code),
    wallet_id uuid references wallets(id),
    system boolean not null,
    active boolean not null,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now()
);

create table if not exists journal_entries (
id uuid primary key,
reference varchar(64) not null unique,
description text,
entry_type varchar(30) not null,
status varchar(20) not null default 'POSTED',
correlation_id uuid not null,
idempotency_key varchar(128) unique,
reverses_entry_id uuid references journal_entries(id),
posted_at timestamptz not null default now(),
created_by varchar(64) not null,
created_at timestamptz not null default now()
);

create table if not exists journal_entry_lines(
    id uuid primary key,
    journal_entry_id uuid not null references journal_entries(id),
    ledger_account_id uuid not null references ledger_accounts(id),
    currency_code varchar(3) not null references currencies(code),
    debit bigint not null default 0,
    credit bigint not null default 0,
    balance_after bigint,
    created_at timestamptz not null default now(),

    constraint chk_debit_credit check(
        (debit > 0 and credit = 0) or (credit > 0 and debit = 0)
    )
);