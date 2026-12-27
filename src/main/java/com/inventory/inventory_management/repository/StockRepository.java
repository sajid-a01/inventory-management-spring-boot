package com.inventory.inventory_management.repository;

import com.inventory.inventory_management.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockRepository
        extends JpaRepository<StockMovement, Long> {

    List<StockMovement>
    findByProductIdOrderByCreatedAtDesc(Long productId);
}
