CREATE TABLE partner_support_types
(
    partner_id   UUID         NOT NULL,
    support_type VARCHAR(255) NOT NULL
);

CREATE TABLE partners
(
    id                       UUID         NOT NULL,
    created_by               VARCHAR(255),
    last_modified_by         VARCHAR(255),
    created_at               TIMESTAMP WITHOUT TIME ZONE,
    updated_at               TIMESTAMP WITHOUT TIME ZONE,
    version                  SMALLINT     NOT NULL,
    name                     VARCHAR(255) NOT NULL,
    contact_name             VARCHAR(255) NOT NULL,
    contact_occupation       VARCHAR(255) NOT NULL,
    contact_phone            VARCHAR(255) NOT NULL,
    contact_email            VARCHAR(255) NOT NULL,
    category                 VARCHAR(255) NOT NULL,
    type                     VARCHAR(255) NOT NULL,
    field                    VARCHAR(255) NOT NULL,
    geographic_coverage      VARCHAR(255) NOT NULL,
    equal_opportunity_policy VARCHAR(255) NOT NULL,
    plans_to_hire_next_year  VARCHAR(255) NOT NULL,
    logo                     VARCHAR(255),
    is_user                  BOOLEAN,
    address                  VARCHAR(255) NOT NULL,
    city                     VARCHAR(255),
    state                    VARCHAR(255),
    country                  VARCHAR(255),
    latitude                 DOUBLE PRECISION,
    longitude                DOUBLE PRECISION,
    CONSTRAINT pk_partners PRIMARY KEY (id)
);

ALTER TABLE partner_support_types
    ADD CONSTRAINT fk_partner_support_types_on_partner_entity FOREIGN KEY (partner_id) REFERENCES partners (id);