package com.example.Spring2.service;

import com.example.Spring2.entity.Customer;
import com.example.Spring2.entity.Orders;
import com.example.Spring2.entity.Product;
import com.example.Spring2.repository.CustomerRepository;
import com.example.Spring2.repository.OrderRepository;
import com.example.Spring2.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private CustomerRepository custRepo;

    @Autowired
    private ProductRepository productRepo;

    public Orders placeOrder(Long custId, Long prodId, int qty) {

        Customer customer = custRepo.findById(custId).orElse(null);

        if (customer != null) {

            Product product = productRepo.findById(prodId).orElse(null);

            if (product != null) {

                if (product.getQuantity() >= qty) {

                    // Reduce available stock
                    product.setQuantity(product.getQuantity() - qty);
                    productRepo.save(product);

                    Orders order = new Orders();
                    order.setCustomer(customer);
                    order.setProduct(product);
                    order.setQuantityOrdered(qty);
                    order.setTotalPrice(product.getPrice() * qty);

                    return orderRepo.save(order);
                }
            }
        }

        return null;
    }
    public Long countOrdersByCustomer(Long customerId) {
        return orderRepo.countOrder(customerId);
    }

    public Double getTotalAmountByCustomer(Long customerId) {
        Double amount = orderRepo.totalAmount(customerId);
        return amount == null ? 0.0 : amount;
    }

    public Double getTotalRevenue() {
        Double revenue = orderRepo.totalRevenue();
        return revenue == null ? 0.0 : revenue;
    }
    public List<Orders> getAllOrders() {
        return orderRepo.findAll();
    }
}