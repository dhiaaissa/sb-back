-- Author: Oussema sahbeni
-- Date: 2025-03-17

CREATE TABLE matched_job_offers
(
    id                                       UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    job_offer_id                             UUID             NOT NULL,
    user_id                                  UUID             NOT NULL,
    distance_in_meters                       DOUBLE PRECISION NOT NULL,
    distance_in_km                           DOUBLE PRECISION NOT NULL,
    exact_match                              BOOLEAN          NOT NULL,
    matching_score                           DOUBLE PRECISION NOT NULL,
    estimated_travel_time_by_car_in_minutes  DOUBLE PRECISION NOT NULL,
    estimated_travel_time_by_bike_in_minutes DOUBLE PRECISION NOT NULL,
    estimated_travel_time_by_foot_in_minutes DOUBLE PRECISION NOT NULL,
    distance_category                        VARCHAR(50)      NOT NULL,
    days_since_posted                        BIGINT           NOT NULL,
    matched_at                               TIMESTAMP        DEFAULT now(),

    CONSTRAINT fk_matched_job_offer_job FOREIGN KEY (job_offer_id) REFERENCES job_offers (id) ON DELETE CASCADE,
    CONSTRAINT fk_matched_job_offer_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);

-- Indexes for performance optimization
CREATE INDEX idx_matched_job_offer_user ON matched_job_offers (user_id);
CREATE INDEX idx_matched_job_offer_job ON matched_job_offers (job_offer_id);

-- Table to store matching criteria
CREATE TABLE matched_criteria
(
    id                   SERIAL PRIMARY KEY,
    matched_job_offer_id UUID NOT NULL,
    criteria             TEXT NOT NULL,
    CONSTRAINT fk_matched_criteria FOREIGN KEY (matched_job_offer_id) REFERENCES matched_job_offers (id) ON DELETE CASCADE
);

-- Table to store missing user data
CREATE TABLE missing_user_data
(
    id                   SERIAL PRIMARY KEY,
    matched_job_offer_id UUID NOT NULL,
    missing_data         TEXT NOT NULL,
    CONSTRAINT fk_missing_user_data FOREIGN KEY (matched_job_offer_id) REFERENCES matched_job_offers (id) ON DELETE CASCADE
);
