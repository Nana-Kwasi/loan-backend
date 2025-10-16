-- Update the users_role_check constraint to include new roles
ALTER TABLE users DROP CONSTRAINT IF EXISTS users_role_check;

ALTER TABLE users ADD CONSTRAINT users_role_check 
CHECK (role IN (
    'SYSTEM_ADMIN',
    'CSA', 
    'LOAN_PROCESSING_OFFICER',
    'CREDIT_MANAGER',
    'COMPLIANCE_OFFICER',
    'BRANCH_MANAGER',
    'LOAN_OFFICER'
));
