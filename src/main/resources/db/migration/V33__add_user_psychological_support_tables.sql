CREATE TABLE user_psychological_support(
        user_id UUID NOT NULL,
        psychological_support_id UUID NOT NULL,
        PRIMARY KEY (user_id, psychological_support_id),
        CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id),
        CONSTRAINT fk_psychological_support FOREIGN KEY (psychological_support_id) REFERENCES psychological_support(id)
);
