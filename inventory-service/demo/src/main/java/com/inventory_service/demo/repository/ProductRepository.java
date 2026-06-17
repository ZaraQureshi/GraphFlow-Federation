package com.inventory_service.demo.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.inventory_service.demo.model.Product;

@Repository
public class ProductRepository {

    private static final Map<String, Product> PRODUCTS = new HashMap<>();

    static {
        PRODUCTS.put("SKU-A1", new Product(
            "SKU-A1",
            "Laptop",
            "High-performance laptop",
            999.99,
            15,
            "WH-MAIN"
        ));

        PRODUCTS.put("SKU-B2", new Product(
            "SKU-B2",
            "Wireless Mouse",
            "Ergonomic wireless mouse",
            29.99,
            150,
            "WH-MAIN"
        ));

        PRODUCTS.put("SKU-C3", new Product(
            "SKU-C3",
            "USB-C Cable",
            "Durable USB-C charging cable",
            15.99,
            500,
            "WH-BACKUP"
        ));
    }

    public Product findBySku(String sku) {
        return PRODUCTS.get(sku);
    }

    public List<Product> findBySkus(List<String> skus) {
        return skus.stream()
            .map(PRODUCTS::get)
            .filter(p -> p != null)
            .collect(Collectors.toList());
    }

    public Integer getInventory(String sku) {
        Product product = PRODUCTS.get(sku);
        return product != null ? product.getStock() : 0;
    }
}
