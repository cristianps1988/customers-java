package com.example.Clientes.servicio;
import com.example.Clientes.modelo.Customer;
import java.util.List;


public interface ICustomerService {
        public List <Customer> listCustomers();
        public Customer  findCustomerById (Integer  customerId);
        public void saveCustomer (Customer customer);
        public void deleteCustomer (Customer customer);
        List<Customer> findByCustomerNameContaining(String name);

}
