-- Insert sample data for Loan Management System
-- Run this script after creating tables

-- Insert system settings
INSERT INTO system_settings (setting_key, setting_value, description) VALUES
('default_interest_rate', '12.5', 'Default annual interest rate for loans'),
('max_loan_amount', '1000000', 'Maximum loan amount allowed'),
('min_loan_amount', '10000', 'Minimum loan amount allowed'),
('branch_approval_limit', '500000', 'Maximum amount branch manager can approve'),
('loan_processing_fee', '2.5', 'Processing fee percentage'),
('late_payment_penalty', '5.0', 'Late payment penalty percentage per month');

-- Insert sample users (passwords are hashed for 'password123')
INSERT INTO users (username, email, password, first_name, last_name, role, branch, phone, status) VALUES
('admin', 'admin@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'System', 'Administrator', 'SYSTEM_ADMIN', 'Head Office', '+1234567890', 'ACTIVE'),
('credit.manager', 'credit.manager@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Mark', 'Johnson', 'CREDIT_MANAGER', 'Main Branch', '+1234567891', 'ACTIVE'),
('branch.manager', 'branch.manager@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Sarah', 'Williams', 'BRANCH_MANAGER', 'Main Branch', '+1234567892', 'ACTIVE'),
('loan.officer', 'loan.officer@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Linda', 'Brown', 'LOAN_OFFICER', 'Main Branch', '+1234567893', 'ACTIVE'),
('csa.alice', 'csa.alice@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Alice', 'Davis', 'CSA', 'Main Branch', '+1234567894', 'ACTIVE'),
('compliance.officer', 'compliance.officer@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Thomas', 'Wilson', 'COMPLIANCE_OFFICER', 'Head Office', '+1234567895', 'ACTIVE');

-- Insert sample customers
INSERT INTO customers (customer_id, first_name, last_name, email, phone, id_number, date_of_birth, address, occupation, monthly_income, credit_score, status, created_by) VALUES
('CUST001', 'John', 'Smith', 'john.smith@email.com', '+1987654321', 'ID123456789', '1985-03-15', '123 Main St, City, State', 'Software Engineer', 75000.00, 750, 'ACTIVE', 5),
('CUST002', 'Mary', 'Johnson', 'mary.johnson@email.com', '+1987654322', 'ID123456790', '1990-07-22', '456 Oak Ave, City, State', 'Teacher', 45000.00, 720, 'ACTIVE', 5),
('CUST003', 'Robert', 'Brown', 'robert.brown@email.com', '+1987654323', 'ID123456791', '1988-11-08', '789 Pine St, City, State', 'Business Owner', 120000.00, 780, 'ACTIVE', 5),
('CUST004', 'Jennifer', 'Davis', 'jennifer.davis@email.com', '+1987654324', 'ID123456792', '1992-05-12', '321 Elm St, City, State', 'Nurse', 55000.00, 740, 'ACTIVE', 5),
('CUST005', 'Michael', 'Wilson', 'michael.wilson@email.com', '+1987654325', 'ID123456793', '1987-09-30', '654 Maple Dr, City, State', 'Accountant', 65000.00, 760, 'ACTIVE', 5);

-- Insert sample loans
INSERT INTO loans (loan_number, customer_id, amount, interest_rate, duration_months, purpose, collateral_description, status, created_by, created_at) VALUES
('LOAN001', 1, 150000.00, 12.5, 24, 'Home Renovation', 'Property Deed', 'PENDING', 5, '2024-01-15 10:30:00'),
('LOAN002', 2, 75000.00, 12.5, 18, 'Education', 'Future Salary', 'VERIFIED', 5, '2024-01-16 14:20:00'),
('LOAN003', 3, 300000.00, 12.5, 36, 'Business Expansion', 'Commercial Property', 'APPROVED', 5, '2024-01-17 09:15:00'),
('LOAN004', 4, 50000.00, 12.5, 12, 'Medical Emergency', 'Personal Guarantee', 'DISBURSED', 5, '2024-01-18 11:45:00'),
('LOAN005', 5, 100000.00, 12.5, 24, 'Vehicle Purchase', 'Vehicle Title', 'ACTIVE', 5, '2024-01-19 16:30:00');

-- Update some loans with review and approval information
UPDATE loans SET 
    reviewed_by = 4,
    review_notes = 'Documents verified. Customer has stable income and good credit score.',
    status = 'VERIFIED'
WHERE loan_number = 'LOAN002';

UPDATE loans SET 
    reviewed_by = 4,
    review_notes = 'All documents in order. Business plan reviewed.',
    approved_by = 2,
    approval_notes = 'Approved based on strong business plan and collateral.',
    status = 'APPROVED'
WHERE loan_number = 'LOAN003';

UPDATE loans SET 
    reviewed_by = 4,
    review_notes = 'Medical documents verified.',
    approved_by = 2,
    approval_notes = 'Approved for medical emergency.',
    disbursed_by = 1,
    disbursement_date = '2024-01-20',
    due_date = '2025-01-20',
    status = 'DISBURSED'
WHERE loan_number = 'LOAN004';

UPDATE loans SET 
    reviewed_by = 4,
    review_notes = 'Vehicle documents and insurance verified.',
    approved_by = 3,
    approval_notes = 'Approved within branch limit.',
    disbursed_by = 1,
    disbursement_date = '2024-01-21',
    due_date = '2026-01-21',
    status = 'ACTIVE'
WHERE loan_number = 'LOAN005';

-- Insert sample audit logs
INSERT INTO audit_logs (user_id, action, entity_type, entity_id, new_values, ip_address, user_agent) VALUES
(5, 'CREATE_CUSTOMER', 'CUSTOMER', 1, '{"first_name": "John", "last_name": "Smith", "email": "john.smith@email.com"}', '192.168.1.100', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36'),
(5, 'CREATE_LOAN', 'LOAN', 1, '{"amount": 150000.00, "purpose": "Home Renovation"}', '192.168.1.100', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36'),
(4, 'VERIFY_LOAN', 'LOAN', 2, '{"status": "VERIFIED", "review_notes": "Documents verified. Customer has stable income and good credit score."}', '192.168.1.101', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36'),
(2, 'APPROVE_LOAN', 'LOAN', 3, '{"status": "APPROVED", "approval_notes": "Approved based on strong business plan and collateral."}', '192.168.1.102', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36');

-- Insert sample notifications
INSERT INTO notifications (loan_id, customer_id, user_id, type, title, message, status, sent_via, sent_at) VALUES
(1, 1, 5, 'LOAN_CREATED', 'Loan Application Submitted', 'Your loan application LOAN001 has been submitted and is under review.', 'SENT', 'EMAIL', '2024-01-15 10:35:00'),
(2, 2, 5, 'LOAN_VERIFIED', 'Loan Application Verified', 'Your loan application LOAN002 has been verified and forwarded for approval.', 'SENT', 'EMAIL', '2024-01-16 14:25:00'),
(3, 3, 2, 'LOAN_APPROVED', 'Loan Application Approved', 'Congratulations! Your loan application LOAN003 has been approved.', 'SENT', 'EMAIL', '2024-01-17 09:20:00'),
(4, 4, 1, 'LOAN_DISBURSED', 'Loan Disbursed', 'Your loan LOAN004 has been disbursed to your account.', 'SENT', 'EMAIL', '2024-01-20 11:50:00');
