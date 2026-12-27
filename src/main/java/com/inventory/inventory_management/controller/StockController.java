package com.inventory.inventory_management.controller;

import com.inventory.inventory_management.dto.StockRequest;
import com.inventory.inventory_management.dto.StockResponse;
import com.inventory.inventory_management.service.StockService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    private  final StockService stockService;

    public StockController(StockService stockService){
        this.stockService = stockService;
    }

    @PostMapping("/add/{productId}")
    public StockResponse addStock(
            @PathVariable Long productId,
            @Valid @RequestBody StockRequest request){

        return stockService.addStock(
                productId,request.quantity());
    }

    @PostMapping("/remove/{productId}")
    public StockResponse removeStock(
            @PathVariable Long productId,
            @Valid @RequestBody StockRequest request){

        return stockService.removeStock(productId,
                request.quantity());
    }

    @GetMapping("/history/{productId}")
    public List<StockResponse> getHistory(
            @PathVariable Long productId){

        return stockService.getHistory(productId);
    }
}
