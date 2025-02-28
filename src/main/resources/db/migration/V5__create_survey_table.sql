-- Create Survey Table
CREATE TABLE survey_entity
(
    id          UUID PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    description TEXT,
    category    VARCHAR(255),
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version     SMALLINT     NOT NULL
);

-- Create Question Table
CREATE TABLE question_entity
(
    id             UUID PRIMARY KEY,
    value          TEXT         NOT NULL,
    question_order INTEGER,
    question_type  VARCHAR(255) NOT NULL,
    survey_id      UUID         NOT NULL,
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version        SMALLINT     NOT NULL,
    FOREIGN KEY (survey_id) REFERENCES survey_entity (id)
);

-- Create AnswerOptions Table
CREATE TABLE answer_options_entity
(
    id           UUID PRIMARY KEY,
    value        TEXT     NOT NULL,
    option_order INTEGER,
    question_id  UUID     NOT NULL,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version      SMALLINT NOT NULL,
    FOREIGN KEY (question_id) REFERENCES question_entity (id)
);

-- Create UserAnswer Table
CREATE TABLE user_answer_entity
(
    id               UUID PRIMARY KEY,
    user_answer      TEXT,
    question_id      UUID     NOT NULL,
    answer_option_id UUID,
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version          SMALLINT NOT NULL,
    FOREIGN KEY (question_id) REFERENCES question_entity (id),
    FOREIGN KEY (answer_option_id) REFERENCES answer_options_entity (id)
);