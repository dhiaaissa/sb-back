ALTER TABLE psychological_support
    DROP COLUMN address;

ALTER TABLE psychological_support
    DROP COLUMN description;

ALTER TABLE social_support
    DROP COLUMN address;

ALTER TABLE psychological_support
    RENAME COLUMN city to resource_city;

ALTER TABLE social_support
    RENAME COLUMN city to resource_city;

ALTER TABLE psychological_support
    ADD COLUMN date      date,
    ADD COLUMN duration  VARCHAR(255),
    ADD COLUMN address   VARCHAR(255) NOT NULL,
    ADD COLUMN city      VARCHAR(255),
    ADD COLUMN state     VARCHAR(255),
    ADD COLUMN country   VARCHAR(255),
    ADD COLUMN latitude  DOUBLE PRECISION,
    ADD COLUMN longitude DOUBLE PRECISION;

ALTER TABLE social_support
    ADD COLUMN address   VARCHAR(255) NOT NULL,
    ADD COLUMN city      VARCHAR(255),
    ADD COLUMN state     VARCHAR(255),
    ADD COLUMN country   VARCHAR(255),
    ADD COLUMN latitude  DOUBLE PRECISION,
    ADD COLUMN longitude DOUBLE PRECISION;

ALTER TABLE directories
    RENAME COLUMN city TO directory_city;

ALTER TABLE directories
    DROP COLUMN address;

ALTER TABLE directories
    ADD COLUMN address   VARCHAR(255) NOT NULL,
    ADD COLUMN city      VARCHAR(255),
    ADD COLUMN state     VARCHAR(255),
    ADD COLUMN country   VARCHAR(255),
    ADD COLUMN latitude  DOUBLE PRECISION,
    ADD COLUMN longitude DOUBLE PRECISION;