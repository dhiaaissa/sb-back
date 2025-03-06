-- Author: Oussema sahbeni
-- Date: 2025-02-27

CREATE TABLE IF NOT EXISTS skills
(
    id                    UUID PRIMARY KEY,
    name                  VARCHAR(255) NOT NULL,
    profile_usage_count   INT          NOT NULL DEFAULT 0,
    job_offer_usage_count INT          NOT NULL DEFAULT 0,
    popularity_score      DOUBLE PRECISION,
    --     Auditing
    created_by            VARCHAR(255),
    last_modified_by      VARCHAR(255),
    created_at            TIMESTAMP WITHOUT TIME ZONE,
    updated_at            TIMESTAMP WITHOUT TIME ZONE,
    version               SMALLINT     NOT NULL
);