package com.example.bulkdata.dto;

import com.example.bulkdata.model.Product;
import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponse(Long id, String name, BigDecimal price, int quantity, Instant createdAt) {
    public static ProductResponse from(Product p) {
        return new ProductResponse(p.getId(), p.getName(), p.getPrice(), p.getQuantity(), p.getCreatedAt());
    }
}