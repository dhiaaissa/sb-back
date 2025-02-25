-- Create Education Entity Table
CREATE TABLE IF NOT EXISTS education_entity
(
    id                 UUID PRIMARY KEY,
    user_id            UUID     NOT NULL,
    level_of_education VARCHAR(255),
    type_of_education  VARCHAR(255),
    created_by         VARCHAR(255),
    last_modified_by   VARCHAR(255),
    created_at         TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at         TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version            SMALLINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users (id)
);

-- Create Training Entity Table
CREATE TABLE IF NOT EXISTS training_entity
(
    id                    UUID PRIMARY KEY,
    user_id               UUID     NOT NULL,
    has_training          BOOLEAN,
    training_name         VARCHAR(255),
    has_desired_training  BOOLEAN,
    desired_training_name VARCHAR(255),
    created_by            VARCHAR(255),
    last_modified_by      VARCHAR(255),
    created_at            TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at            TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version               SMALLINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users (id)
);

-- Create User Constraints Entity Table
CREATE TABLE IF NOT EXISTS user_constraints_entity
(
    id                UUID PRIMARY KEY,
    user_id           UUID     NOT NULL,
    constraints_type  VARCHAR(255),
    availability_type VARCHAR(255),
    created_by        VARCHAR(255),
    last_modified_by  VARCHAR(255),
    created_at        TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at        TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version           SMALLINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users (id)
);

-- Create Work Experience Entity Table
CREATE TABLE IF NOT EXISTS work_experience_entity
(
    id                        UUID PRIMARY KEY,
    user_id                   UUID     NOT NULL,
    has_work_experience       BOOLEAN,
    work_category             VARCHAR(255),
    start_year                TIMESTAMP,
    end_year                  TIMESTAMP,
    has_related_work_training BOOLEAN,
    related_work_training     VARCHAR(255),
    created_by                VARCHAR(255),
    last_modified_by          VARCHAR(255),
    created_at                TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at                TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version                   SMALLINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users (id)
);