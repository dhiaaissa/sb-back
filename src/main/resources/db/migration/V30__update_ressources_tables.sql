ALTER TABLE financial_support
    ADD COLUMN score INTEGER DEFAULT 0;
ALTER TABLE social_support
    ADD COLUMN score INTEGER DEFAULT 0;
ALTER TABLE psychological_support
    ADD COLUMN score INTEGER DEFAULT 0;
