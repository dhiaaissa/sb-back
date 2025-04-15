ALTER TABLE partners
    ADD CONSTRAINT unique_contact_email UNIQUE (contact_email);
