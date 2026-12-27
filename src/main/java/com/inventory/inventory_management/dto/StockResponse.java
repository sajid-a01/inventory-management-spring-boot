package com.inventory.inventory_management.dto;

import com.inventory.inventory_management.entity.Movement;

import java.time.LocalDateTime;

public record StockResponse(
        Long movementId,
        Long productId,
        Movement type,
        Integer quantiy,
        LocalDateTime createdAt
) {
}
