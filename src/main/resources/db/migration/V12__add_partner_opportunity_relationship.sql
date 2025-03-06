ALTER TABLE job_offers
    ADD COLUMN partner_id UUID REFERENCES partners (id);

ALTER table trainings
    ADD COLUMN partner_id UUID REFERENCES partners (id);