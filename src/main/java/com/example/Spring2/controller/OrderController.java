package com.example.Spring2.controller;


import com.example.Spring2.entity.Orders;
import com.example.Spring2.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    OrderService service;

    @PostMapping("/{customerId}/{productId}/{qty}")
    public Orders placeOrder(@PathVariable Long customerId ,@PathVariable Long productId ,@PathVariable int qty){

        return service.placeOrder(customerId,productId,qty);
    }


    @GetMapping
    List<Orders> getAllOrders(){
        return service.getAllOrders();
    }
    @GetMapping("/count/{customerId}")
    public Long countOrders(@PathVariable Long customerId) {
        return service.countOrdersByCustomer(customerId);
    }

    @GetMapping("/amount/{customerId}")
    public Double totalAmount(@PathVariable Long customerId) {
        return service.getTotalAmountByCustomer(customerId);
    }

    @GetMapping("/revenue")
    public Double totalRevenue() {
        return service.getTotalRevenue();
    }
}