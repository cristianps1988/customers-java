CREATE DATABASE IF NOT EXISTS customers;
USE customers;

CREATE TABLE IF NOT EXISTS customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    customer_address VARCHAR(200),
    customer_phone VARCHAR(20),
    customer_email VARCHAR(100),
    document_type VARCHAR(50),
    document_number VARCHAR(50),
    birth_date DATE,
    customer_city VARCHAR(100),
    department VARCHAR(100),
    customer_country VARCHAR(100)
);

-- Insert some sample data
INSERT INTO customer (customer_name, customer_address, customer_phone, customer_email, document_type, document_number, birth_date, customer_city, department, customer_country) VALUES
('John Doe', '123 Main St', '555-1234', 'john.doe@email.com', 'CC', '12345678', '1990-01-15', 'Bogotá', 'Cundinamarca', 'Colombia'),
('Jane Smith', '456 Oak Ave', '555-5678', 'jane.smith@email.com', 'CC', '87654321', '1985-05-20', 'Medellín', 'Antioquia', 'Colombia'),
('Carlos García', '789 Pine St', '555-9012', 'carlos.garcia@email.com', 'CC', '11111111', '1992-11-30', 'Cali', 'Valle del Cauca', 'Colombia');