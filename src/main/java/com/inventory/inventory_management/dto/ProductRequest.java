package com.inventory.inventory_management.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductRequest(

        @NotBlank(message = "Product name is required")
        String name,

        @NotNull(message =  "Price is Required")
        @DecimalMax(value = "0.01", message = "Price must be posotive")
        BigDecimal price
) {
}
