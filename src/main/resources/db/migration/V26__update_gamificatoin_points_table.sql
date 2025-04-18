ALTER TABLE gamification_points
    ADD COLUMN daily_checkout TIMESTAMP DEFAULT NULL,
    ADD COLUMN streak_of_days INT DEFAULT 0;
