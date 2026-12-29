package com.example.bulkdata.service;

import com.example.bulkdata.dto.*;
import com.example.bulkdata.exception.ResourceNotFoundException;
import com.example.bulkdata.model.Product;
import com.example.bulkdata.repository.ProductRepository;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public List<ProductResponse> createAll(List<ProductRequest> requests) {
        List<Product> products = requests.stream()
                .map(r -> new Product(r.name().trim(), r.price(), r.quantity()))
                .toList();
        return repository.saveAll(products).stream().map(ProductResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> findAll(int page, int size) {
        if (page < 0 || size < 1 || size > 1000) {
            throw new IllegalArgumentException("page must be >= 0 and size between 1 and 1000");
        }
        Page<Product> result = repository.findAll(PageRequest.of(page, size, Sort.by("id")));
        return new PageResponse<>(result.getContent().stream().map(ProductResponse::from).toList(),
                page, size, result.getTotalElements(), result.getTotalPages());
    }

    @Transactional
    public List<ProductResponse> updateAll(List<ProductUpdate> updates) {
        List<Long> ids = updates.stream().map(ProductUpdate::id).toList();
        Map<Long, Product> found = findExisting(ids);
        return updates.stream().map(u -> {
            Product product = found.get(u.id());
            product.update(u.name().trim(), u.price(), u.quantity());
            return ProductResponse.from(product);
        }).toList();
    }

    @Transactional
    public void deleteAll(List<Long> ids) {
        findExisting(ids);
        repository.deleteAllByIdInBatch(ids);
    }

    private Map<Long, Product> findExisting(List<Long> ids) {
        if (new HashSet<>(ids).size() != ids.size()) {
            throw new IllegalArgumentException("Duplicate ids in request");
        }
        Map<Long, Product> found = repository.findAllById(ids).stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));
        List<Long> missing = ids.stream().filter(id -> !found.containsKey(id)).toList();
        if (!missing.isEmpty()) {
            throw new ResourceNotFoundException("Products not found: " + missing);
        }
        return found;
    }
}