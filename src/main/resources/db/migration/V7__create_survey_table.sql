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
    user_id          UUID     NOT NULL,
    question_id      UUID     NOT NULL,
    option_id        UUID     NOT NULL,
    created_by       VARCHAR(255),
    last_modified_by VARCHAR(255),
    created_at       TIMESTAMP WITHOUT TIME ZONE,
    updated_at       TIMESTAMP WITHOUT TIME ZONE,
    version          SMALLINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users (id),
    FOREIGN KEY (question_id) REFERENCES survey_questions (id),
    FOREIGN KEY (option_id) REFERENCES question_options (id)
);

CREATE TABLE psychological_state (
                                     id UUID PRIMARY KEY,
                                     score DOUBLE PRECISION NOT NULL,
                                     state_description VARCHAR(255) NOT NULL,
                                     total_score INT NOT NULL,
                                     max_possible_score INT NOT NULL,
                                     user_id UUID NOT NULL,
                                     created_by VARCHAR(255),
                                     last_modified_by VARCHAR(255),
                                     created_at TIMESTAMP WITHOUT TIME ZONE,
                                     updated_at TIMESTAMP WITHOUT TIME ZONE,
                                     version SMALLINT NOT NULL,
                                     FOREIGN KEY (user_id) REFERENCES users (id)
);