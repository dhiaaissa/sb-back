CREATE TABLE IF NOT EXISTS notifications
(
    id               UUID         NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT     NOT NULL,
    type             VARCHAR(255) NOT NULL,
    data             JSONB,
    user_id          UUID         NOT NULL,
    is_read          BOOLEAN      NOT NULL,
    CONSTRAINT pk_notifications PRIMARY KEY (id)
);

-- Create Users Table
CREATE TABLE IF NOT EXISTS users
(
    id                      UUID PRIMARY KEY,
    created_by              VARCHAR(255),
    last_modified_by        VARCHAR(255),
    created_at              TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version                 SMALLINT     NOT NULL,
    first_name              VARCHAR(255) NOT NULL,
    last_name               VARCHAR(255) NOT NULL,
    email                   VARCHAR(255) NOT NULL UNIQUE,
    username                VARCHAR(255) NOT NULL UNIQUE,
    profile_picture         VARCHAR(255),
    locale                  VARCHAR(50),
    gender                  VARCHAR(50),
    notification_preference VARCHAR(50),
    date_of_birth           DATE,
    phone_number            VARCHAR(255),
    secondary_phone_number  VARCHAR(255),
    -- Address details
    address                 VARCHAR(255),
    city                    VARCHAR(100),
    governorate             VARCHAR(100),
    country                 VARCHAR(100),
    latitude                DOUBLE PRECISION,
    longitude               DOUBLE PRECISION,

    village_name            VARCHAR(255),
    street_name             VARCHAR(255),
    marital_status          VARCHAR(50)
);



ALTER TABLE IF EXISTS users
    ADD CONSTRAINT uc_users_email UNIQUE (email);

CREATE INDEX IF NOT EXISTS idx_is_read ON notifications (is_read);

CREATE INDEX IF NOT EXISTS idx_user_id_on_notifications ON notifications (user_id);
