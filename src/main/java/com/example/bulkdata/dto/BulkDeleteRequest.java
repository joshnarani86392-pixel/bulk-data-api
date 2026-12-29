package com.example.bulkdata.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record BulkDeleteRequest(
        @NotEmpty @Size(max = 1000) List<@NotNull Long> ids) {}