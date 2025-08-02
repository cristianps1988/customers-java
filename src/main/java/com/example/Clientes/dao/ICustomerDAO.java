package com.example.Clientes.dao;

import com.example.Clientes.modelo.Customer;
import java.util.List;

public interface ICustomerDAO {
    List<Customer> findAll();
    Customer findById(Integer customerId);
    void save(Customer customer);
    void update(Customer customer);
    void delete(Integer customerId);
    List<Customer> findByNameContaining(String name);
}