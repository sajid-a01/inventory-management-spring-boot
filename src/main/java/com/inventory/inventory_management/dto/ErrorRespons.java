package com.inventory.inventory_management.dto;

import java.time.Instant;
import java.util.Map;

public record ErrorRespons(
        Instant timestamp,
        int status,
        String message,
        String path,
        Map<String, String> error
) {
}
