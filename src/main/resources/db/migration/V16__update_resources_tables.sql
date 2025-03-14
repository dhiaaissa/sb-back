-- Changes for psychological_support table
-- Drop columns that are no longer in the entity
ALTER TABLE psychological_support DROP COLUMN type;
ALTER TABLE psychological_support DROP COLUMN offered_services;
ALTER TABLE psychological_support DROP COLUMN access_mode;
ALTER TABLE psychological_support DROP COLUMN tracking_type;
ALTER TABLE psychological_support DROP COLUMN duration;
-- Add address column
ALTER TABLE psychological_support ADD COLUMN address VARCHAR(255);

-- Changes for social_support table - no structural changes needed as all fields in the entity
-- are already in the table

-- Changes for all tables to match ResourceEntity structure
-- Add link column to psychological_support (already exists in others)
ALTER TABLE psychological_support ADD COLUMN link VARCHAR(255);