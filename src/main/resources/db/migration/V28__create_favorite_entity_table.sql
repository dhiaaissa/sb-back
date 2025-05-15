CREATE TABLE favorites
(
    id            UUID PRIMARY KEY,
    user_id       UUID NOT NULL,
    favorite_type VARCHAR(255) NOT NULL,
    item_id       UUID NOT NULL,
    created_by                VARCHAR(255),
    last_modified_by          VARCHAR(255),
    created_at                TIMESTAMP WITHOUT TIME ZONE,
    updated_at                TIMESTAMP WITHOUT TIME ZONE,
    activated_at              TIMESTAMP WITHOUT TIME ZONE,
    version                   SMALLINT NOT NULL
);
