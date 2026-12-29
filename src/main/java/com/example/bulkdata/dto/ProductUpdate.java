package com.example.bulkdata.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductUpdate(
        @NotNull Long id,
        @NotBlank @Size(max = 100) String name,
        @NotNull @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal price,
        @NotNull @Min(0) Integer quantity) {}