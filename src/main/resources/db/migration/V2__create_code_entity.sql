CREATE TABLE code_entity
(
    id               uuid PRIMARY KEY,
    code             VARCHAR(255) NOT NULL,
    expiration_date  TIMESTAMP WITHOUT TIME ZONE,
    duration         INTEGER      NOT NULL,
    pinCodeStatus    VARCHAR(50)  NOT NULL,
    image_url        VARCHAR(255),
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT     NOT NULL
);

CREATE UNIQUE INDEX uc_codeentity_code ON code_entity (code);