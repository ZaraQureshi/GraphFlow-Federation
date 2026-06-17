package com.inventory_service.demo.controller;

import java.util.List;
import java.util.Map;

import com.inventory_service.demo.model.Product;
import com.inventory_service.demo.service.ProductService;
import com.netflix.graphql.dgs.*;

import lombok.RequiredArgsConstructor;

@DgsComponent
@RequiredArgsConstructor
public class InventoryController {
    private final ProductService service;

    // Query root fields
    @DgsQuery
    public Product product(@InputArgument String sku) {
        return service.findBySku(sku);
    }

    @DgsQuery
    public List<Product> products(@InputArgument List<String> skus) {
        return service.findBySkus(skus);
    }

    @DgsQuery
    public Integer inventory(@InputArgument String sku) {
        return service.getInventory(sku);
    }

    // Federation entity resolver
    @DgsEntityFetcher(name = "Product")
    public Product resolveProductEntity(Map<String, Object> values) {
        String sku = (String) values.get("sku");
        return service.findBySku(sku);
    }
}