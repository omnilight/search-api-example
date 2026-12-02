-- Client lifecycle. Existing rows predate the distinction, so they become
-- active; the default flips afterwards so every row inserted without an
-- explicit status starts as a prospect.
ALTER TABLE clients ADD COLUMN status text NOT NULL DEFAULT 'active';
ALTER TABLE clients ALTER COLUMN status SET DEFAULT 'prospect';
ALTER TABLE clients ADD CONSTRAINT clients_status_check CHECK (status IN ('prospect', 'active'));
