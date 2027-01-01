SPENDWISE TRANSACTION MODULE

PACKAGE: com.example.upi.transaction
COPY: Extract the transaction/ directory into:
backend/src/main/java/com/example/upi/

DATABASE MIGRATION
Create a NEW migration file. Do not edit an already-applied migration:
backend/src/main/resources/db/migration/V4__create_transactions.sql

SQL:
CREATE TABLE transactions (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES app_users(id),
    account_id UUID NOT NULL REFERENCES connected_accounts(id),
    external_id VARCHAR(160),
    source VARCHAR(30) NOT NULL,
    merchant VARCHAR(180) NOT NULL,
    category VARCHAR(100) NOT NULL,
    amount_paise BIGINT NOT NULL CHECK (amount_paise > 0),
    direction VARCHAR(10) NOT NULL CHECK (direction IN ('DEBIT', 'CREDIT')),
    reference_number VARCHAR(100),
    notes VARCHAR(500),
    occurred_at TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_transaction_source_external_account UNIQUE (source, external_id, account_id)
);
CREATE INDEX idx_transactions_user_occurred ON transactions(user_id, occurred_at DESC);
CREATE INDEX idx_transactions_category ON transactions(category);
CREATE INDEX idx_transactions_merchant ON transactions(merchant);

API ENDPOINTS
GET    /api/v1/transactions?userId={uuid}
GET    /api/v1/transactions/{transactionId}?userId={uuid}
POST   /api/v1/transactions?userId={uuid}
PUT    /api/v1/transactions/{transactionId}?userId={uuid}
DELETE /api/v1/transactions/{transactionId}?userId={uuid}

Optional GET filters: accountId, category, search, from, to.
Use ISO-8601 timestamps for from/to. Amounts are stored in paise.

POST JSON example:
{
  "accountId": "YOUR_CONNECTED_ACCOUNT_UUID",
  "externalId": "DEMO-TXN-1001",
  "source": "DEMO",
  "merchant": "BigBasket",
  "category": "Groceries",
  "amountPaise": 125000,
  "direction": "DEBIT",
  "referenceNumber": "UPI123456",
  "notes": "Monthly groceries",
  "occurredAt": "2027-01-01T10:30:00Z"
}

NOTES
- Requires the user and connected_accounts tables/modules already installed.
- Requires spring-boot-starter-data-jpa and spring-boot-starter-validation.
- This is a demo ledger. It does not fetch live PhonePe/Google Pay data.
- User ownership is checked for reads, updates and deletes. For production,
  derive userId from authenticated identity rather than trusting a request parameter.
