package com.inventory.inventory_management.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record StockRequest (

    @NotNull(message = "Quantity is Required")
    @Positive(message = "Quantity must be greate than zero")
    Integer quantity
){
}
