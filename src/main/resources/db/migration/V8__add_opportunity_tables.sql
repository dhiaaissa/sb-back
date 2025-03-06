-- Author: Oussema sahbeni
-- Date: 2025-02-27

CREATE TABLE job_offers
(
    id               UUID PRIMARY KEY,
    title            VARCHAR  NOT NULL,
    description      TEXT     NOT NULL,
    domain           VARCHAR  NOT NULL,
    type             VARCHAR  NOT NULL,
    target_audience  VARCHAR  NOT NULL,
    employment_type  VARCHAR  NOT NULL,
    required_diploma VARCHAR  NOT NULL,
    job_offer_type   VARCHAR  NOT NULL,
    score            DOUBLE PRECISION,
    --     Location
    address          VARCHAR(255),
    city             VARCHAR(100),
    state            VARCHAR(100),
    country          VARCHAR(100),
    latitude         DOUBLE PRECISION,
    longitude        DOUBLE PRECISION,
    --     Auditing
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT NOT NULL
);

CREATE TABLE trainings
(
    id               UUID PRIMARY KEY,
    title            VARCHAR  NOT NULL,
    description      TEXT     NOT NULL,
    domain           VARCHAR  NOT NULL,
    type             VARCHAR  NOT NULL,
    target_audience  VARCHAR  NOT NULL,
    requirement      VARCHAR  NOT NULL,
    start_date       TIMESTAMP WITHOUT TIME ZONE,
    duration_in_days SMALLINT NOT NULL,
    score            DOUBLE PRECISION,
    village_name     VARCHAR(255),
    cost             VARCHAR(255),
    --     Location
    address          VARCHAR(255),
    city             VARCHAR(100),
    state            VARCHAR(100),
    country          VARCHAR(100),
    latitude         DOUBLE PRECISION,
    longitude        DOUBLE PRECISION,
    --     Auditing
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT NOT NULL
);