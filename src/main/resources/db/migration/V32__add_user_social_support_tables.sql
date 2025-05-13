CREATE TABLE user_social_support(
            user_id UUID NOT NULL,
            social_support_id UUID NOT NULL,
            PRIMARY KEY (user_id, social_support_id),
            CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id),
            CONSTRAINT fk_social_support FOREIGN KEY (social_support_id) REFERENCES social_support(id)
);
