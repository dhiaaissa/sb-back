CREATE TABLE IF NOT EXISTS gamification_points
(
    id                        uuid PRIMARY KEY,
    user_id                   UUID, -- Add user_id column
    total_points              INT NOT NULL,
    profile_completion_points INT NOT NULL,
    survey_points             INT NOT NULL,
    daily_challenge_points    INT NOT NULL,
    created_by                VARCHAR(255),
    last_modified_by          VARCHAR(255),
    created_at                TIMESTAMP WITHOUT TIME ZONE,
    updated_at                TIMESTAMP WITHOUT TIME ZONE,
    activated_at              TIMESTAMP WITHOUT TIME ZONE,
    version                   SMALLINT NOT NULL,
    CONSTRAINT fk_gamification_points_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE UNIQUE INDEX IF NOT EXISTS uc_gamification_points_on_id ON gamification_points (id);
CREATE INDEX IF NOT EXISTS idx_gamification_points_user_id ON gamification_points (user_id);
