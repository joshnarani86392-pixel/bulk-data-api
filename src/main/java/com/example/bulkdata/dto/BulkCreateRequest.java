package com.example.bulkdata.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record BulkCreateRequest(
        @NotEmpty @Size(max = 1000) List<@NotNull @Valid ProductRequest> products) {}