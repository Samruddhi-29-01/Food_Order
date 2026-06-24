package com.example.Spring2.controller;

import com.example.Spring2.entity.Customer;
import com.example.Spring2.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    CustomerService service;

    @GetMapping
    public List<Customer> getAllCustomer() {
        return service.getAllCustomers();
    }

    @PostMapping
    public Customer saveCustomer(@RequestBody Customer cust) {
        return service.saveCustomer(cust);
    }

    @GetMapping("/{id}")
    public Optional<Customer> getCustomerById(@PathVariable Long id) {
        return service.getCustomerById(id);
    }

    @GetMapping("/email/{email}")
    public Customer getCustomerByEmail(@PathVariable String email) {
        return service.getCustomerByEmail(email);
    }

    @GetMapping("/city/{city}")
    public List<Customer> getCustomerByCity(@PathVariable String city) {
        return service.getCustomerByCity(city);
    }

    @GetMapping("/age/{age}")
    public List<Customer> getCustomerByAge(@PathVariable int age) {
        return service.getCustomerByAge(age);
    }

    @PostMapping("/list")
    public List<Customer> saveCustomerByList(
            @RequestBody List<Customer> cust) {
        return service.saveCustomerList(cust);
    }

    @PutMapping("/{id}")
    public Customer updateCustomerById(@PathVariable Long id,
                                       @RequestBody Customer cust) {
        return service.updateCustomer(id, cust);
    }
    @GetMapping("/name/{name}")
    public List<Customer> getCustomerByName(@PathVariable String name){
        return service.getCustomerByName(name);
    }
    @DeleteMapping("/{id}")
    public void deleteCustomerById(@PathVariable Long id) {
        service.deleteCustomer(id);
    }
}
