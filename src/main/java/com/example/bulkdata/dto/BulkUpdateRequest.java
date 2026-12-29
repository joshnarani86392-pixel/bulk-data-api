package com.example.bulkdata.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record BulkUpdateRequest(
        @NotEmpty @Size(max = 1000) List<@NotNull @Valid ProductUpdate> products) {}