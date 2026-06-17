package com.order_service.demo.controller;
import java.util.List;
import java.util.Map;


import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsEntityFetcher;
import com.netflix.graphql.dgs.DgsQuery;
import com.order_service.demo.model.Order;
import com.order_service.demo.service.OrderService;

import lombok.RequiredArgsConstructor;

@DgsComponent

// used for dependency injection
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    
    // Query root field
    @DgsQuery
    public Order order(String id) {
        return this.service.findById(id);
    }

    @DgsQuery
    public List<Order> orders(String customerId) {
        return this.service.findByCustomerId(customerId);
    }

    //doubt
    // Federation entity resolver
    // This is called when another service references an Order by its @key
    @DgsEntityFetcher(name = "Order")
    public Order resolveOrderEntity(Map<String, Object> values) {
        String id = (String) values.get("id");
        return this.service.findById(id);
    }
}