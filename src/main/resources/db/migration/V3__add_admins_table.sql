CREATE TABLE IF NOT EXISTS admins
(
    id                      UUID         NOT NULL,
    first_name              VARCHAR(255) NOT NULL,
    last_name               VARCHAR(255) NOT NULL,
    email                   VARCHAR(255) NOT NULL UNIQUE,
    username                VARCHAR(255) NOT NULL UNIQUE,
    profile_picture         VARCHAR(255),
    locale                  VARCHAR(255),
    notification_preference VARCHAR(255),
    phone_number            VARCHAR,
    created_by              VARCHAR(255),
    last_modified_by        VARCHAR(255),
    created_at              TIMESTAMP WITHOUT TIME ZONE,
    updated_at              TIMESTAMP WITHOUT TIME ZONE,
    version                 SMALLINT     NOT NULL,
    CONSTRAINT pk_admins PRIMARY KEY (id)
);
