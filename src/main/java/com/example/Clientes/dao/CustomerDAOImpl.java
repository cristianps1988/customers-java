package com.example.Clientes.dao;

import com.example.Clientes.modelo.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerDAOImpl implements ICustomerDAO {

    @Autowired
    private DataSource dataSource;

    @Override
    public List<Customer> findAll() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customer";
        
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                customers.add(mapRowToCustomer(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding all customers", e);
        }
        
        return customers;
    }

    @Override
    public Customer findById(Integer customerId) {
        String sql = "SELECT * FROM customer WHERE customer_id = ?";
        
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setInt(1, customerId);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRowToCustomer(resultSet);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding customer by id: " + customerId, e);
        }
        
        return null;
    }

    @Override
    public void save(Customer customer) {
        if (customer.getCustomerId() == null) {
            insert(customer);
        } else {
            update(customer);
        }
    }

    private void insert(Customer customer) {
        String sql = "INSERT INTO customer (customer_name, customer_address, customer_phone, " +
                    "customer_email, document_type, document_number, birth_date, " +
                    "customer_city, department, customer_country) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            setCustomerParameters(statement, customer, false);
            statement.executeUpdate();
            
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    customer.setCustomerId(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting customer", e);
        }
    }

    @Override
    public void update(Customer customer) {
        String sql = "UPDATE customer SET customer_name = ?, customer_address = ?, customer_phone = ?, " +
                    "customer_email = ?, document_type = ?, document_number = ?, birth_date = ?, " +
                    "customer_city = ?, department = ?, customer_country = ? WHERE customer_id = ?";
        
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            setCustomerParameters(statement, customer, true);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating customer", e);
        }
    }

    @Override
    public void delete(Integer customerId) {
        String sql = "DELETE FROM customer WHERE customer_id = ?";
        
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setInt(1, customerId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting customer with id: " + customerId, e);
        }
    }

    @Override
    public List<Customer> findByNameContaining(String name) {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customer WHERE customer_name LIKE ?";
        
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, "%" + name + "%");
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    customers.add(mapRowToCustomer(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding customers by name: " + name, e);
        }
        
        return customers;
    }

    private Customer mapRowToCustomer(ResultSet resultSet) throws SQLException {
        Customer customer = new Customer();
        customer.setCustomerId(resultSet.getInt("customer_id"));
        customer.setCustomerName(resultSet.getString("customer_name"));
        customer.setCustomerAddress(resultSet.getString("customer_address"));
        customer.setCustomerPhone(resultSet.getString("customer_phone"));
        customer.setCustomerEmail(resultSet.getString("customer_email"));
        customer.setDocumentType(resultSet.getString("document_type"));
        customer.setDocumentNumber(resultSet.getString("document_number"));
        
        Date birthDate = resultSet.getDate("birth_date");
        if (birthDate != null) {
            customer.setBirthDate(birthDate.toLocalDate());
        }
        
        customer.setCustomerCity(resultSet.getString("customer_city"));
        customer.setDepartment(resultSet.getString("department"));
        customer.setCustomerCountry(resultSet.getString("customer_country"));
        
        return customer;
    }

    private void setCustomerParameters(PreparedStatement statement, Customer customer, boolean includeId) throws SQLException {
        statement.setString(1, customer.getCustomerName());
        statement.setString(2, customer.getCustomerAddress());
        statement.setString(3, customer.getCustomerPhone());
        statement.setString(4, customer.getCustomerEmail());
        statement.setString(5, customer.getDocumentType());
        statement.setString(6, customer.getDocumentNumber());
        
        if (customer.getBirthDate() != null) {
            statement.setDate(7, Date.valueOf(customer.getBirthDate()));
        } else {
            statement.setNull(7, Types.DATE);
        }
        
        statement.setString(8, customer.getCustomerCity());
        statement.setString(9, customer.getDepartment());
        statement.setString(10, customer.getCustomerCountry());
        
        if (includeId) {
            statement.setInt(11, customer.getCustomerId());
        }
    }
}