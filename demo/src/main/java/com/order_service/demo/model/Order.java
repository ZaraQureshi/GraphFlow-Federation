package com.order_service.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class Order {
    private String id;
    private String customerId;
    private OrderStatus status;
    private Double total;
    private List<OrderItem> items;
    private LocalDateTime createdAt;

    public Order(String id, String customerId, OrderStatus status, Double total, List<OrderItem> items,
            LocalDateTime createdAt) {
        this.id = id;
        this.customerId = customerId;
        this.status = status;
        this.total = total;
        this.items = items;
        this.createdAt = createdAt;
    }

    public String getCustomerId() {
        return customerId;
    }
}