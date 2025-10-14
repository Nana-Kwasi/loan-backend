#!/bin/bash

# Database setup script for Loan Management System
# This script sets up the PostgreSQL database for the Loan Management application

echo "🏦 Setting up Loan Management System Database..."

# Check if PostgreSQL is running
if ! pg_isready -q; then
    echo "❌ PostgreSQL is not running. Please start PostgreSQL first."
    exit 1
fi

echo "✅ PostgreSQL is running"

# Set database connection parameters
DB_NAME="Visitors database"
DB_USER="postgres"
DB_HOST="localhost"
DB_PORT="5432"

# Function to run SQL file
run_sql_file() {
    local file=$1
    local description=$2
    
    echo "📄 $description..."
    if psql -h $DB_HOST -p $DB_PORT -U $DB_USER -f "$file"; then
        echo "✅ $description completed successfully"
    else
        echo "❌ $description failed"
        exit 1
    fi
}

# Step 1: Create database
echo "📊 Step 1: Creating database..."
run_sql_file "01_create_database.sql" "Creating database"

# Step 2: Create tables and indexes
echo "📊 Step 2: Creating tables and indexes..."
run_sql_file "02_create_tables.sql" "Creating tables and indexes"

# Step 3: Insert sample data
echo "📊 Step 3: Inserting sample data..."
read -p "Do you want to insert sample data? (y/n): " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
    run_sql_file "03_insert_sample_data.sql" "Inserting sample data"
else
    echo "⏭️  Skipping sample data insertion"
fi

echo ""
echo "🎉 Database setup completed successfully!"
echo ""
echo "📋 Next steps:"
echo "1. Start your Spring Boot application with: mvn spring-boot:run"
echo "2. Access the application at: http://localhost:8080"
echo "3. Test the API endpoints"
echo ""
echo "🔑 Demo user credentials (if sample data was inserted):"
echo "   Admin: admin / password123"
echo "   CSA: csa.alice / password123"
echo "   Credit Manager: credit.manager / password123"
echo "   Branch Manager: branch.manager / password123"
echo "   Loan Officer: loan.officer / password123"
echo "   Compliance Officer: compliance.officer / password123"
echo ""
echo "🌐 API Base URL: http://localhost:8080/api"
echo "🎨 Frontend URL: http://localhost:3000"
