-- Add id_type column to customers table
ALTER TABLE customers ADD COLUMN IF NOT EXISTS id_type VARCHAR(20);

-- Update existing records with default ID type
UPDATE customers SET id_type = 'GHANA_CARD' WHERE id_type IS NULL;

-- Make id_type NOT NULL after setting default values
ALTER TABLE customers ALTER COLUMN id_type SET NOT NULL;

-- Add check constraint for valid ID types
ALTER TABLE customers ADD CONSTRAINT check_id_type 
CHECK (id_type IN ('GHANA_CARD', 'VOTERS_ID', 'PASSPORT'));

-- Add comment to the column
COMMENT ON COLUMN customers.id_type IS 'Type of identification document: GHANA_CARD, VOTERS_ID, or PASSPORT';
