CREATE TABLE account (
    id BIGINT PRIMARY KEY,
    owner VARCHAR(20) NOT NULL UNIQUE,
    number VARCHAR(10) NOT NULL UNIQUE,
    national_id VARCHAR(10) NOT NULL,
    balance DECIMAL(12, 2) NOT NULL
);
CREATE TABLE audit_event (
    id BIGINT PRIMARY KEY,
    actor VARCHAR(20) NOT NULL,
    detail VARCHAR(100) NOT NULL
);
