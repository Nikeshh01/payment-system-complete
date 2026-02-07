package com.payment.system.validation.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequest {

    @NotNull(message = "Amount cannot be null")
    @Min(value = 1, message = "Amount must be greater than 0")
    private Long amount;

    @Min(value = 1, message = "Quantity must be at least 1")
    private Long quantity;

    @NotEmpty(message = "Product name cannot be empty")
    private String name;

    @NotEmpty(message = "Currency is required")
    private String currency;
}