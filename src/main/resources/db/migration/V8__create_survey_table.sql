CREATE TABLE surveys
(
    id               UUID PRIMARY KEY,
    title            VARCHAR(255) NOT NULL,
    description      TEXT,
    category         VARCHAR(255),
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT     NOT NULL
);

CREATE TABLE survey_questions
(
    id               UUID PRIMARY KEY,
    value            TEXT         NOT NULL,
    question_order   INTEGER,
    question_type    VARCHAR(255) NOT NULL,
    survey_id        UUID         NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT     NOT NULL,
    FOREIGN KEY (survey_id) REFERENCES surveys (id)
);

CREATE TABLE question_options
(
    id               UUID PRIMARY KEY,
    value            TEXT     NOT NULL,
    option_order     INTEGER,
    option_score     INTEGER,
    question_id      UUID     NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT NOT NULL,
    FOREIGN KEY (question_id) REFERENCES survey_questions (id)
);

CREATE TABLE user_answers
(
    id               UUID PRIMARY KEY,
    user_id          UUID NOT NULL,
    survey_id        UUID NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT NOT NULL
);