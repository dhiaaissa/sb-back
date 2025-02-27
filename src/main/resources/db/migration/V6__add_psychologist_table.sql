-- Author: Oussema sahbeni
-- Date: 2025-02-26
CREATE TABLE psychologists
(
    id               UUID PRIMARY KEY,
    first_name       VARCHAR(255) NOT NULL,
    last_name        VARCHAR(255) NOT NULL,
    email            VARCHAR(255) UNIQUE,
    address          VARCHAR(255),
    phone_number     VARCHAR(255),
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    activated_at     TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT     NOT NULL
);