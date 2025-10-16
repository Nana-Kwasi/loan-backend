-- Insert admin user for Loan Management System
-- This script creates the admin user with proper password hash

-- Insert admin user (password is hashed for 'password123')
INSERT INTO users (username, email, password, first_name, last_name, role, branch, phone, status) VALUES
('admin', 'admin@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'System', 'Administrator', 'SYSTEM_ADMIN', 'Head Office', '+1234567890', 'ACTIVE')
ON CONFLICT (username) DO NOTHING;

-- Insert other demo users
INSERT INTO users (username, email, password, first_name, last_name, role, branch, phone, status) VALUES
('credit.manager', 'credit.manager@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Mark', 'Johnson', 'CREDIT_MANAGER', 'Main Branch', '+1234567891', 'ACTIVE'),
('branch.manager', 'branch.manager@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Sarah', 'Williams', 'BRANCH_MANAGER', 'Main Branch', '+1234567892', 'ACTIVE'),
('loan.officer', 'loan.officer@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Linda', 'Brown', 'LOAN_OFFICER', 'Main Branch', '+1234567893', 'ACTIVE'),
('csa.alice', 'csa.alice@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Alice', 'Davis', 'CSA', 'Main Branch', '+1234567894', 'ACTIVE'),
('compliance.officer', 'compliance.officer@loansystem.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Thomas', 'Wilson', 'COMPLIANCE_OFFICER', 'Head Office', '+1234567895', 'ACTIVE')
ON CONFLICT (username) DO NOTHING;

-- Insert system settings
INSERT INTO system_settings (setting_key, setting_value, description) VALUES
('default_interest_rate', '12.5', 'Default annual interest rate for loans'),
('max_loan_amount', '1000000', 'Maximum loan amount allowed'),
('min_loan_amount', '10000', 'Minimum loan amount allowed'),
('branch_approval_limit', '500000', 'Maximum amount branch manager can approve'),
('loan_processing_fee', '2.5', 'Processing fee percentage'),
('late_payment_penalty', '5.0', 'Late payment penalty percentage per month')
ON CONFLICT (setting_key) DO NOTHING;

SELECT 'Admin users and system settings inserted successfully!' as status;


