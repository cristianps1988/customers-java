package com.example.Clientes.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();
            
            var resultSet = statement.executeQuery(
                "SELECT COUNT(*) FROM information_schema.tables " +
                "WHERE table_schema = 'customers' AND table_name = 'customer'"
            );
            
            resultSet.next();
            int tableCount = resultSet.getInt(1);
            
            if (tableCount == 0) {
                statement.executeUpdate(
                    "CREATE TABLE customer (" +
                    "customer_id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "customer_name VARCHAR(100) NOT NULL, " +
                    "customer_address VARCHAR(200), " +
                    "customer_phone VARCHAR(20), " +
                    "customer_email VARCHAR(100), " +
                    "document_type VARCHAR(50), " +
                    "document_number VARCHAR(50), " +
                    "birth_date DATE, " +
                    "customer_city VARCHAR(100), " +
                    "department VARCHAR(100), " +
                    "customer_country VARCHAR(100)" +
                    ")"
                );
                
                statement.executeUpdate(
                    "INSERT INTO customer (customer_name, customer_address, customer_phone, customer_email, document_type, document_number, birth_date, customer_city, department, customer_country) VALUES " +
                    "('John Doe', '123 Main St', '555-1234', 'john.doe@email.com', 'CC', '12345678', '1990-01-15', 'Bogotá', 'Cundinamarca', 'Colombia'), " +
                    "('Jane Smith', '456 Oak Ave', '555-5678', 'jane.smith@email.com', 'CC', '87654321', '1985-05-20', 'Medellín', 'Antioquia', 'Colombia'), " +
                    "('Carlos García', '789 Pine St', '555-9012', 'carlos.garcia@email.com', 'CC', '11111111', '1992-11-30', 'Cali', 'Valle del Cauca', 'Colombia')"
                );
                
                System.out.println("Database table created and initialized with sample data");
            } else {
                System.out.println("Database table already exists");
            }
        } catch (Exception e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }
}