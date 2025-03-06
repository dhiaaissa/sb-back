-- Author: Oussema sahbeni
-- Date: 2025-03-03

CREATE TABLE user_skills
(
    user_id  uuid NOT NULL,
    skill_id uuid NOT NULL,
    PRIMARY KEY (user_id, skill_id),
    FOREIGN KEY (user_id) REFERENCES users (id),
    FOREIGN KEY (skill_id) REFERENCES skills (id)
);

