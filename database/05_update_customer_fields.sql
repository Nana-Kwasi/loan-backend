-- Migration script to update customer table to match exact field specifications
-- This script updates the customers table to have only the 8 required fields

-- First, drop the old columns that are no longer needed
ALTER TABLE customers DROP COLUMN IF EXISTS first_name;
ALTER TABLE customers DROP COLUMN IF EXISTS last_name;
ALTER TABLE customers DROP COLUMN IF EXISTS email;
ALTER TABLE customers DROP COLUMN IF EXISTS phone;
ALTER TABLE customers DROP COLUMN IF EXISTS id_number;
ALTER TABLE customers DROP COLUMN IF EXISTS gender;
ALTER TABLE customers DROP COLUMN IF EXISTS city;
ALTER TABLE customers DROP COLUMN IF EXISTS region;
ALTER TABLE customers DROP COLUMN IF EXISTS id_type;
ALTER TABLE customers DROP COLUMN IF EXISTS occupation;
ALTER TABLE customers DROP COLUMN IF EXISTS monthly_income;
ALTER TABLE customers DROP COLUMN IF EXISTS credit_score;
ALTER TABLE customers DROP COLUMN IF EXISTS account_number;

-- Add the new required columns
ALTER TABLE customers ADD COLUMN IF NOT EXISTS name VARCHAR(200) NOT NULL;
ALTER TABLE customers ADD COLUMN IF NOT EXISTS phone_number VARCHAR(20) NOT NULL;
ALTER TABLE customers ADD COLUMN IF NOT EXISTS id_card VARCHAR(50) UNIQUE NOT NULL;

-- Update existing columns to be NOT NULL if they aren't already
ALTER TABLE customers ALTER COLUMN marital_status SET NOT NULL;
ALTER TABLE customers ALTER COLUMN employment_status SET NOT NULL;
ALTER TABLE customers ALTER COLUMN employer_name SET NOT NULL;
ALTER TABLE customers ALTER COLUMN date_of_birth SET NOT NULL;
ALTER TABLE customers ALTER COLUMN address SET NOT NULL;

-- Add comments for documentation
COMMENT ON COLUMN customers.name IS 'Full name of the customer';
COMMENT ON COLUMN customers.marital_status IS 'Marital status of the customer';
COMMENT ON COLUMN customers.employment_status IS 'Employment status of the customer';
COMMENT ON COLUMN customers.employer_name IS 'Name of the employer';
COMMENT ON COLUMN customers.date_of_birth IS 'Date of birth of the customer';
COMMENT ON COLUMN customers.id_card IS 'ID card number of the customer';
COMMENT ON COLUMN customers.address IS 'Address of the customer';
COMMENT ON COLUMN customers.phone_number IS 'Phone number of the customer';


