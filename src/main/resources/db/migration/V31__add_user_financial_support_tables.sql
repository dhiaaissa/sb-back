CREATE TABLE user_financial_support(
    user_id UUID NOT NULL,
    financial_support_id UUID NOT NULL,
    PRIMARY KEY (user_id, financial_support_id),
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_financial_support FOREIGN KEY (financial_support_id) REFERENCES financial_support(id)
);
