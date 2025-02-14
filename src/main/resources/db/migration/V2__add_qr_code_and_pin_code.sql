CREATE TABLE pincode_entity
(
    id              uuid,
    code            VARCHAR(255) NOT NULL,
    expiration_date TIMESTAMP WITHOUT TIME ZONE,
    used            BOOLEAN      NOT NULL,
    CONSTRAINT pk_pincodeentity PRIMARY KEY (id)
);

CREATE TABLE qrcode_entity
(
    id               uuid,
    pin_code_id      uuid,
    expiration_date  TIMESTAMP WITHOUT TIME ZONE,
    image_url        VARCHAR(255),
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT NOT NULL,
    CONSTRAINT pk_qrcodeentity PRIMARY KEY (id)
);


ALTER TABLE qrcode_entity
    ADD CONSTRAINT uc_qrcodeentity_pin_code UNIQUE (pin_code_id);

ALTER TABLE qrcode_entity
    ADD CONSTRAINT FK_QRCODEENTITY_ON_PIN_CODE FOREIGN KEY (pin_code_id) REFERENCES pincode_entity (id);