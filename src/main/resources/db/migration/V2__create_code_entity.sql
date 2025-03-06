CREATE TABLE IF NOT EXISTS codes
(
    id                        uuid PRIMARY KEY,
    code                      VARCHAR(255) NOT NULL,
    user_id                   uuid,
    expiration_date           TIMESTAMP WITHOUT TIME ZONE,
    validity_period_in_months INTEGER      NOT NULL,
    status                    VARCHAR(50)  NOT NULL,
    image_url                 VARCHAR(255),
    created_by                VARCHAR(255),
    last_modified_by          VARCHAR(255),
    created_at                TIMESTAMP WITHOUT TIME ZONE,
    updated_at                TIMESTAMP WITHOUT TIME ZONE,
    activated_at              TIMESTAMP WITHOUT TIME ZONE,
    version                   SMALLINT     NOT NULL
);

CREATE UNIQUE INDEX IF NOT EXISTS uc_codes_on_code ON codes (code);