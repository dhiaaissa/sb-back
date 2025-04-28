ALTER TABLE financial_support
    ADD COLUMN is_favorite BOOLEAN DEFAULT FALSE;
ALTER TABLE social_support
    ADD COLUMN is_favorite BOOLEAN DEFAULT FALSE;
ALTER TABLE psychological_support
    ADD COLUMN is_favorite BOOLEAN DEFAULT FALSE;
