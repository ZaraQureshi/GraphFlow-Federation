package com.order_service.demo.repository;
import org.springframework.stereotype.Repository;

import com.order_service.demo.model.Order;
import com.order_service.demo.model.OrderItem;
import com.order_service.demo.model.OrderStatus;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Repository
public class OrderRepository {

    private static final Map<String, Order> ORDERS = new HashMap<>();

    static {
        ORDERS.put("ORD-001", new Order(
            "ORD-001",
            "CUST-001",
            OrderStatus.DELIVERED,
            150.00,
            List.of(
                new OrderItem("SKU-A1", 2, 50.00),
                new OrderItem("SKU-B2", 1, 50.00)
            ),
            LocalDateTime.now().minusDays(5)
        ));

        ORDERS.put("ORD-002", new Order(
            "ORD-002",
            "CUST-001",
            OrderStatus.PROCESSING,
            200.00,
            List.of(
                new OrderItem("SKU-C3", 3, 66.67)
            ),
            LocalDateTime.now().minusHours(2)
        ));

        ORDERS.put("ORD-003", new Order(
            "ORD-003",
            "CUST-002",
            OrderStatus.SHIPPED,
            75.00,
            List.of(
                new OrderItem("SKU-A1", 1, 75.00)
            ),
            LocalDateTime.now().minusDays(1)
        ));
    }

    public Order findById(String id) {
        return ORDERS.get(id);
    }

    public List<Order> findByCustomerId(String customerId) {
        return ORDERS.values().stream()
            .filter(order -> order.getCustomerId().equals(customerId))
            .collect(Collectors.toList());
    }
}
