ALTER TABLE psychologists
    RENAME TO directories;

ALTER TABLE directories
    ADD COLUMN type VARCHAR(50) NOT NULL DEFAULT 'PSYCHOLOGIST';

ALTER TABLE directories
    RENAME COLUMN first_name TO name;

ALTER TABLE directories
    DROP COLUMN last_name;

ALTER TABLE directories
    ADD COLUMN city VARCHAR(255);