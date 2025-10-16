-- Migration script to add comprehensive loan application fields
-- This script adds all the new fields required for the comprehensive loan application form

-- Personal Information fields
ALTER TABLE loans ADD COLUMN first_name VARCHAR(100);
ALTER TABLE loans ADD COLUMN surname VARCHAR(100);
ALTER TABLE loans ADD COLUMN middle_name VARCHAR(100);
ALTER TABLE loans ADD COLUMN maiden_name VARCHAR(100);
ALTER TABLE loans ADD COLUMN date_of_birth DATE;
ALTER TABLE loans ADD COLUMN gender VARCHAR(20);
ALTER TABLE loans ADD COLUMN nationality VARCHAR(50);
ALTER TABLE loans ADD COLUMN place_of_birth VARCHAR(100);
ALTER TABLE loans ADD COLUMN marital_status VARCHAR(20);
ALTER TABLE loans ADD COLUMN number_of_dependents INTEGER;
ALTER TABLE loans ADD COLUMN residential_address TEXT;
ALTER TABLE loans ADD COLUMN postal_address TEXT;
ALTER TABLE loans ADD COLUMN landmark VARCHAR(200);
ALTER TABLE loans ADD COLUMN residential_status VARCHAR(50);
ALTER TABLE loans ADD COLUMN years_at_current_address INTEGER;

-- Identification fields
ALTER TABLE loans ADD COLUMN id_type VARCHAR(50);
ALTER TABLE loans ADD COLUMN id_number VARCHAR(50);
ALTER TABLE loans ADD COLUMN id_issue_date DATE;
ALTER TABLE loans ADD COLUMN id_expiry_date DATE;
ALTER TABLE loans ADD COLUMN ssf_number VARCHAR(50);

-- Contact Information fields
ALTER TABLE loans ADD COLUMN mobile_number VARCHAR(20);
ALTER TABLE loans ADD COLUMN email_address VARCHAR(100);
ALTER TABLE loans ADD COLUMN telephone_home VARCHAR(20);
ALTER TABLE loans ADD COLUMN telephone_office VARCHAR(20);

-- Employment Details fields
ALTER TABLE loans ADD COLUMN employer_name VARCHAR(200);
ALTER TABLE loans ADD COLUMN employer_address TEXT;
ALTER TABLE loans ADD COLUMN occupation VARCHAR(100);
ALTER TABLE loans ADD COLUMN position_held VARCHAR(100);
ALTER TABLE loans ADD COLUMN years_in_current_job INTEGER;
ALTER TABLE loans ADD COLUMN previous_employment TEXT;

-- Loan Request fields
ALTER TABLE loans ADD COLUMN amount_requested DECIMAL(15,2);
ALTER TABLE loans ADD COLUMN loan_duration_months INTEGER;
ALTER TABLE loans ADD COLUMN purpose_of_loan TEXT;
ALTER TABLE loans ADD COLUMN customer_account_number VARCHAR(50);

-- Next of Kin / Emergency Contact fields
ALTER TABLE loans ADD COLUMN contact_person_name VARCHAR(200);
ALTER TABLE loans ADD COLUMN relationship_to_applicant VARCHAR(50);
ALTER TABLE loans ADD COLUMN contact_person_phone VARCHAR(20);

-- Financial / Income Details fields
ALTER TABLE loans ADD COLUMN gross_annual_income DECIMAL(15,2);
ALTER TABLE loans ADD COLUMN net_monthly_income DECIMAL(15,2);
ALTER TABLE loans ADD COLUMN monthly_expenses DECIMAL(15,2);
ALTER TABLE loans ADD COLUMN existing_loans TEXT;
ALTER TABLE loans ADD COLUMN disposable_income DECIMAL(15,2);

-- Declaration & Consent fields
ALTER TABLE loans ADD COLUMN signature_date DATE;
ALTER TABLE loans ADD COLUMN information_correct BOOLEAN DEFAULT FALSE;
ALTER TABLE loans ADD COLUMN authorization_debit BOOLEAN DEFAULT FALSE;

-- Add comments for documentation
COMMENT ON COLUMN loans.first_name IS 'First name(s) of the loan applicant';
COMMENT ON COLUMN loans.surname IS 'Surname of the loan applicant';
COMMENT ON COLUMN loans.middle_name IS 'Middle name(s) of the loan applicant';
COMMENT ON COLUMN loans.maiden_name IS 'Maiden name of the loan applicant';
COMMENT ON COLUMN loans.date_of_birth IS 'Date of birth of the loan applicant';
COMMENT ON COLUMN loans.gender IS 'Gender of the loan applicant';
COMMENT ON COLUMN loans.nationality IS 'Nationality of the loan applicant';
COMMENT ON COLUMN loans.place_of_birth IS 'Country/Place of birth of the loan applicant';
COMMENT ON COLUMN loans.marital_status IS 'Marital status of the loan applicant';
COMMENT ON COLUMN loans.number_of_dependents IS 'Number of dependents';
COMMENT ON COLUMN loans.residential_address IS 'Residential address of the loan applicant';
COMMENT ON COLUMN loans.postal_address IS 'Postal address of the loan applicant';
COMMENT ON COLUMN loans.landmark IS 'Landmark near the residence';
COMMENT ON COLUMN loans.residential_status IS 'Residential status (own/rent/etc.)';
COMMENT ON COLUMN loans.years_at_current_address IS 'Years at current address';
COMMENT ON COLUMN loans.id_type IS 'Type of identification document';
COMMENT ON COLUMN loans.id_number IS 'Identification document number';
COMMENT ON COLUMN loans.id_issue_date IS 'Issue date of identification document';
COMMENT ON COLUMN loans.id_expiry_date IS 'Expiry date of identification document';
COMMENT ON COLUMN loans.ssf_number IS 'Social Security Fund number';
COMMENT ON COLUMN loans.mobile_number IS 'Mobile phone number';
COMMENT ON COLUMN loans.email_address IS 'Email address';
COMMENT ON COLUMN loans.telephone_home IS 'Home telephone number';
COMMENT ON COLUMN loans.telephone_office IS 'Office telephone number';
COMMENT ON COLUMN loans.employer_name IS 'Name of employer';
COMMENT ON COLUMN loans.employer_address IS 'Address of employer';
COMMENT ON COLUMN loans.occupation IS 'Occupation/Job title';
COMMENT ON COLUMN loans.position_held IS 'Position held at work';
COMMENT ON COLUMN loans.years_in_current_job IS 'Years in current job';
COMMENT ON COLUMN loans.previous_employment IS 'Previous employment details if less than 3 years';
COMMENT ON COLUMN loans.amount_requested IS 'Amount requested for loan';
COMMENT ON COLUMN loans.loan_duration_months IS 'Loan duration in months';
COMMENT ON COLUMN loans.purpose_of_loan IS 'Purpose of the loan';
COMMENT ON COLUMN loans.customer_account_number IS 'Customer account number if already a customer';
COMMENT ON COLUMN loans.contact_person_name IS 'Name of emergency contact person';
COMMENT ON COLUMN loans.relationship_to_applicant IS 'Relationship to applicant';
COMMENT ON COLUMN loans.contact_person_phone IS 'Phone number of emergency contact';
COMMENT ON COLUMN loans.gross_annual_income IS 'Gross annual income';
COMMENT ON COLUMN loans.net_monthly_income IS 'Net monthly income';
COMMENT ON COLUMN loans.monthly_expenses IS 'Monthly expenses (rent, insurance, etc.)';
COMMENT ON COLUMN loans.existing_loans IS 'Existing loans details (lender, amount, remaining months)';
COMMENT ON COLUMN loans.disposable_income IS 'Disposable income';
COMMENT ON COLUMN loans.signature_date IS 'Date of signature';
COMMENT ON COLUMN loans.information_correct IS 'Agreement that all information is correct';
COMMENT ON COLUMN loans.authorization_debit IS 'Authorization to debit salary/account for repayment';


