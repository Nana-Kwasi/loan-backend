#!/bin/bash

# Database migration script for Loan Management System
# This script runs all database migrations in order

echo "Starting database migrations for Loan Management System..."

# Database connection parameters
DB_HOST="localhost"
DB_PORT="5432"
DB_NAME="loan_system_db"
DB_USER="postgres"

# Check if database exists
echo "Checking if database exists..."
if ! psql -h $DB_HOST -p $DB_PORT -U $DB_USER -lqt | cut -d \| -f 1 | grep -qw $DB_NAME; then
    echo "Database $DB_NAME does not exist. Creating it..."
    createdb -h $DB_HOST -p $DB_PORT -U $DB_USER $DB_NAME
fi

# Run migrations in order
echo "Running migration: 01_create_database.sql"
psql -h $DB_HOST -p $DB_PORT -U $DB_USER -d $DB_NAME -f 01_create_database.sql

echo "Running migration: 02_create_tables.sql"
psql -h $DB_HOST -p $DB_PORT -U $DB_USER -d $DB_NAME -f 02_create_tables.sql

echo "Running migration: 03_insert_sample_data.sql"
psql -h $DB_HOST -p $DB_PORT -U $DB_USER -d $DB_NAME -f 03_insert_sample_data.sql

echo "Running migration: 04_add_comprehensive_loan_fields.sql"
psql -h $DB_HOST -p $DB_PORT -U $DB_USER -d $DB_NAME -f 04_add_comprehensive_loan_fields.sql

echo "Running migration: 05_update_customer_fields.sql"
psql -h $DB_HOST -p $DB_PORT -U $DB_USER -d $DB_NAME -f 05_update_customer_fields.sql

echo "Running migration: 06_add_id_type_to_customers.sql"
psql -h $DB_HOST -p $DB_PORT -U $DB_USER -d $DB_NAME -f 06_add_id_type_to_customers.sql

echo "Running migration: insert_admin_user.sql"
psql -h $DB_HOST -p $DB_PORT -U $DB_USER -d $DB_NAME -f insert_admin_user.sql

echo "All migrations completed successfully!"
echo "Database is ready for use."
