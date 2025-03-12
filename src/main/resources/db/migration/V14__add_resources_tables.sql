CREATE TABLE financial_support
(
    id               UUID         NOT NULL,
    name             VARCHAR(255) NOT NULL,
    description      VARCHAR(255) NOT NULL,
    partner_id       UUID,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT     NOT NULL,
    type             VARCHAR(255) NOT NULL,
    link             VARCHAR(255),
    start_date       date,
    end_date         date,
    CONSTRAINT pk_financial_support PRIMARY KEY (id)
);

CREATE TABLE psychological_support
(
    id               UUID         NOT NULL,
    name             VARCHAR(255) NOT NULL,
    description      VARCHAR(255) NOT NULL,
    partner_id       UUID,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT     NOT NULL,
    type             VARCHAR(255) NOT NULL,
    city             VARCHAR(255) NOT NULL,
    offered_services VARCHAR(255),
    target           VARCHAR(255),
    access_mode      VARCHAR(255),
    tracking_type    VARCHAR(255),
    duration         VARCHAR(255),
    responsible      VARCHAR(255),
    CONSTRAINT pk_psychological_support PRIMARY KEY (id)
);

CREATE TABLE social_support
(
    id               UUID         NOT NULL,
    name             VARCHAR(255) NOT NULL,
    description      VARCHAR(255) NOT NULL,
    partner_id       UUID,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT     NOT NULL,
    type             VARCHAR(255) NOT NULL,
    city             VARCHAR(255),
    offered_services VARCHAR(255),
    address          VARCHAR(255),
    organizer        VARCHAR(255),
    link             VARCHAR(255),
    date             date,
    CONSTRAINT pk_social_support PRIMARY KEY (id)
);

ALTER TABLE financial_support
    ADD CONSTRAINT FK_FINANCIAL_SUPPORT_ON_PARTNER FOREIGN KEY (partner_id) REFERENCES partners (id);

ALTER TABLE psychological_support
    ADD CONSTRAINT FK_PSYCHOLOGICAL_SUPPORT_ON_PARTNER FOREIGN KEY (partner_id) REFERENCES partners (id);

ALTER TABLE social_support
    ADD CONSTRAINT FK_SOCIAL_SUPPORT_ON_PARTNER FOREIGN KEY (partner_id) REFERENCES partners (id);