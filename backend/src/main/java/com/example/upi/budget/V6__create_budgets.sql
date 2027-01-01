CREATE TABLE budgets (
 id UUID PRIMARY KEY,
 user_id UUID NOT NULL REFERENCES app_users(id),
 category VARCHAR(100) NOT NULL,
 limit_paise BIGINT NOT NULL CHECK (limit_paise > 0),
 month_start DATE NOT NULL,
 created_at TIMESTAMP WITH TIME ZONE NOT NULL,
 CONSTRAINT uk_budget_user_category_month UNIQUE(user_id, category, month_start)
);
CREATE INDEX idx_budgets_user_month ON budgets(user_id, month_start);
