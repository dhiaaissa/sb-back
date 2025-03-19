ALTER TABLE user_answers
    ADD COLUMN survey_id UUID;

ALTER TABLE user_answers
    ADD CONSTRAINT fk_survey
        FOREIGN KEY (survey_id) REFERENCES surveys (id);