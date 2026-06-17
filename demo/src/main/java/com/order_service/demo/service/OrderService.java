package com.order_service.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.order_service.demo.model.Order;
import com.order_service.demo.repository.OrderRepository;

@Service
public class OrderService {
    private final OrderRepository repo;
    public OrderService(OrderRepository repo){
        this.repo=repo;
    }
    
    public Order findById(String id) {
        return this.repo.findById(id);
    }

    public List<Order> findByCustomerId(String customerId) {
        return this.repo.findByCustomerId(customerId);
    }
}
