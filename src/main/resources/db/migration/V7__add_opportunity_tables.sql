-- Author: Oussema sahbeni
-- Date: 2025-02-27

-- Create job_offers table (child table of opportunities)
CREATE TABLE job_offers
(
    id               UUID PRIMARY KEY,
    title            VARCHAR  NOT NULL,
    description      TEXT     NOT NULL,
    domain           VARCHAR  NOT NULL,
    type             VARCHAR  NOT NULL,
    target_audience  VARCHAR  NOT NULL,
    duration         VARCHAR  NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT NOT NULL,
    employment_type  VARCHAR  NOT NULL,
    sector           VARCHAR  NOT NULL
);

-- Create trainings table (another child table of opportunities)
CREATE TABLE trainings
(
    id               UUID PRIMARY KEY,
    title            VARCHAR  NOT NULL,
    description      TEXT     NOT NULL,
    domain           VARCHAR  NOT NULL,
    type             VARCHAR  NOT NULL,
    target_audience  VARCHAR  NOT NULL,
    duration         VARCHAR  NOT NULL,
    requirement      VARCHAR  NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT NOT NULL
);

-- Create job_offer_skills join table
CREATE TABLE job_offer_skills
(
    job_offer_id UUID NOT NULL REFERENCES job_offers (id) ON DELETE CASCADE,
    skill_id     UUID NOT NULL REFERENCES skills (id) ON DELETE CASCADE,
    PRIMARY KEY (job_offer_id, skill_id)
);
