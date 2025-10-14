-- Create database for Loan Management System
-- Run this script as PostgreSQL superuser (postgres)

-- Create the database
CREATE DATABASE "Visitors database";

-- Connect to the database
\c "Visitors database";

-- Grant privileges
GRANT ALL ON SCHEMA public TO postgres;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO postgres;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO postgres;
