CREATE TABLE recurring_payments (
 id UUID PRIMARY KEY,
 user_id UUID NOT NULL REFERENCES app_users(id),
 account_id UUID REFERENCES connected_accounts(id),
 merchant VARCHAR(180) NOT NULL,
 category VARCHAR(100) NOT NULL,
 amount_paise BIGINT NOT NULL CHECK (amount_paise > 0),
 frequency VARCHAR(20) NOT NULL CHECK (frequency IN ('WEEKLY','MONTHLY','QUARTERLY','YEARLY')),
 next_due_date DATE NOT NULL,
 active BOOLEAN NOT NULL DEFAULT TRUE,
 created_at TIMESTAMP WITH TIME ZONE NOT NULL
);
CREATE INDEX idx_recurring_user_due ON recurring_payments(user_id,next_due_date);
