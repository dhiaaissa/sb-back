CREATE TABLE favorite_job_offer_entity (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    job_offer_id UUID NOT NULL,
    favorited_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT fk_job_offer FOREIGN KEY (job_offer_id) REFERENCES job_offers (id),
    CONSTRAINT unique_user_job_offer UNIQUE (user_id, job_offer_id)
);
