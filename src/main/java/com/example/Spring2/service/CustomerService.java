package com.example.Spring2.service;

import com.example.Spring2.entity.Customer;
import com.example.Spring2.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    public Optional<Customer> getCustomerById(Long id) {
        return repository.findById(id);
    }

    public Customer getCustomerByEmail(String email) {
        return repository.findByEmail(email).orElse(null);
    }

    public List<Customer> getCustomerByCity(String city) {
        return repository.findByCity(city);
    }

    public List<Customer> getCustomerByAge(int age) {
        return repository.findByAgeGreaterThan(age);
    }

    public List<Customer> saveCustomerList(List<Customer> cust) {
        return repository.saveAll(cust);
    }

    public Customer updateCustomer(Long id, Customer cust) {

        Customer existingCust = repository.findById(id).orElse(null);

        if (existingCust != null) {

            existingCust.setName(cust.getName());
            existingCust.setAge(cust.getAge());
            existingCust.setEmail(cust.getEmail());
            existingCust.setPassword(cust.getPassword());
            existingCust.setBankUserName(cust.getBankUserName());
            existingCust.setCity(cust.getCity());

            return repository.save(existingCust);
        }

        return null;
    }

    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
    public List<Customer> getCustomerByName(String name){
        return repository.findByName(name);
    }
}