CREATE TABLE transactions (

    id BIGSERIAL PRIMARY KEY,

    wallet_id BIGINT NOT NULL,

    amount NUMERIC(19, 2) NOT NULL,

    type VARCHAR(20) NOT NULL,

    status VARCHAR(20) NOT NULL,

    reference VARCHAR(100) NOT NULL UNIQUE,

    failure_reason VARCHAR(255),

    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_transactions_wallet
        FOREIGN KEY (wallet_id)
        REFERENCES wallets(id)

);