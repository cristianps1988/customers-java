package com.example.Clientes.servicio;
import com.example.Clientes.modelo.Customer;
import com.example.Clientes.dao.ICustomerDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CustomerService implements ICustomerService {

    @Autowired
    private ICustomerDAO customerDAO;
    @Override
    public List<Customer> listCustomers() {
        return customerDAO.findAll();
    }

    @Override
    public Customer findCustomerById(Integer customerId) {
     Customer  customer=customerDAO.findById(customerId);
     return customer ;
    }

    @Override
    public void saveCustomer(Customer customer) {
        customerDAO.save(customer);
    }

    @Override
    public void deleteCustomer(Customer customer) {
        customerDAO.delete(customer.getCustomerId());
    }

    @Override
    public List<Customer> findByCustomerNameContaining(String name) {
        return customerDAO.findByNameContaining(name);
    }


}
