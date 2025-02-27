-- Create Survey Table
CREATE TABLE survey_entity
(
    id               UUID PRIMARY KEY,
    title            VARCHAR(255) NOT NULL,
    description      TEXT,
    category         VARCHAR(255),
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version          SMALLINT     NOT NULL
);

-- Create Question Table
CREATE TABLE question_entity
(
    id               UUID PRIMARY KEY,
    value            TEXT     NOT NULL,
    question_order   INTEGER,
    survey_id        UUID     NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version          SMALLINT NOT NULL,
    FOREIGN KEY (survey_id) REFERENCES survey_entity (id)
);

-- Create Answer Table
CREATE TABLE answer_entity
(
    id               UUID PRIMARY KEY,
    value            TEXT     NOT NULL,
    user_value       TEXT,
    answer_order     INTEGER,
    question_id      UUID     NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version          SMALLINT NOT NULL,
    FOREIGN KEY (question_id) REFERENCES question_entity (id)
);

-- Create UserAnswer Table
CREATE TABLE user_answer_entity
(
    id               UUID PRIMARY KEY,
    user_answer      TEXT     NOT NULL,
    question_id      UUID     NOT NULL,
    answer_option_id UUID     NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version          SMALLINT NOT NULL,
    FOREIGN KEY (question_id) REFERENCES question_entity (id),
    FOREIGN KEY (answer_option_id) REFERENCES answer_entity (id)
);