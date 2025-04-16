CREATE TABLE IF NOT EXISTS psychological_support_tags
(
    support_id UUID NOT NULL,
    tag        TEXT NOT NULL,
    PRIMARY KEY (support_id, tag),
    FOREIGN KEY (support_id) REFERENCES psychological_support (id) ON DELETE CASCADE
);
