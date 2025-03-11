CREATE TABLE psychological_state
(
    id                 UUID PRIMARY KEY,
    score              DOUBLE PRECISION NOT NULL,
    state_description  VARCHAR(255)     NOT NULL,
    total_score        INT              NOT NULL,
    max_possible_score INT              NOT NULL,
    user_id            UUID             NOT NULL,
    created_by         VARCHAR(255),
    last_modified_by   VARCHAR(255),
    created_at         TIMESTAMP WITHOUT TIME ZONE,
    updated_at         TIMESTAMP WITHOUT TIME ZONE,
    version            SMALLINT         NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users (id)
);