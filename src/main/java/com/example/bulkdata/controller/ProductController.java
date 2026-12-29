package com.example.bulkdata.controller;

import com.example.bulkdata.dto.*;
import com.example.bulkdata.service.ProductService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    public List<ProductResponse> create(@Valid @RequestBody BulkCreateRequest request) {
        return service.createAll(request.products());
    }

    @GetMapping
    public PageResponse<ProductResponse> list(@RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "100") int size) {
        return service.findAll(page, size);
    }

    @PutMapping("/bulk")
    public List<ProductResponse> update(@Valid @RequestBody BulkUpdateRequest request) {
        return service.updateAll(request.products());
    }

    @DeleteMapping("/bulk")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Valid @RequestBody BulkDeleteRequest request) {
        service.deleteAll(request.ids());
    }
}