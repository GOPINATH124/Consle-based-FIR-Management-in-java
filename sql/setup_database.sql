-- Digital Police FIR Management System Database Setup
-- Run this script in MySQL to create the database and tables

-- Create Database
CREATE DATABASE IF NOT EXISTS police_fir_system;
USE police_fir_system;

-- Create FIR Table
CREATE TABLE IF NOT EXISTS fir (
    fir_id INT AUTO_INCREMENT PRIMARY KEY,
    fir_number VARCHAR(50) UNIQUE NOT NULL,
    complainant_name VARCHAR(100) NOT NULL,
    complainant_contact VARCHAR(15) NOT NULL,
    complainant_address TEXT NOT NULL,
    accused_name VARCHAR(100),
    accused_address TEXT,
    crime_type VARCHAR(100) NOT NULL,
    crime_description TEXT NOT NULL,
    crime_location VARCHAR(200) NOT NULL,
    crime_date DATETIME NOT NULL,
    registered_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    investigating_officer VARCHAR(100),
    police_station VARCHAR(100) NOT NULL,
    status ENUM('Registered', 'Under Investigation', 'Closed', 'Pending') DEFAULT 'Registered',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create index for faster search
CREATE INDEX idx_fir_number ON fir(fir_number);
CREATE INDEX idx_complainant ON fir(complainant_name);
CREATE INDEX idx_status ON fir(status);

-- Insert sample data (optional)
INSERT INTO fir (fir_number, complainant_name, complainant_contact, complainant_address, 
                 accused_name, accused_address, crime_type, crime_description, 
                 crime_location, crime_date, investigating_officer, police_station, status)
VALUES 
('FIR/2026/001', 'John Doe', '9876543210', '123 Main Street, City', 
 'Unknown', 'Unknown', 'Theft', 'Mobile phone theft from public place', 
 'Central Market', '2026-01-05 14:30:00', 'Inspector Smith', 'Central Police Station', 'Under Investigation'),
 
('FIR/2026/002', 'Jane Smith', '9876543211', '456 Park Avenue, City', 
 'Mike Johnson', '789 Oak Street', 'Fraud', 'Online transaction fraud', 
 'Online', '2026-01-04 10:00:00', 'Inspector Brown', 'Cyber Crime Unit', 'Registered');

-- Display success message
SELECT 'Database and tables created successfully!' AS Status;
