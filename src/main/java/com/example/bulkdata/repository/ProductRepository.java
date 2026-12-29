package com.example.bulkdata.repository;

import com.example.bulkdata.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}