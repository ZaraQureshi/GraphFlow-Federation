package com.inventory_service.demo.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.inventory_service.demo.model.Product;
import com.inventory_service.demo.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product findBySku(String sku) {
        return this.repo.findBySku(sku);
    }

    public List<Product> findBySkus(List<String> skus) {
        return this.repo.findBySkus(skus);
    }

    public Integer getInventory(String sku) {

        return this.repo.getInventory(sku);
    }
}
