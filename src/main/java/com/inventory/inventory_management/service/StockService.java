package com.inventory.inventory_management.service;


import com.inventory.inventory_management.dto.StockResponse;
import com.inventory.inventory_management.entity.Movement;
import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.entity.StockMovement;
import com.inventory.inventory_management.repository.ProductRepository;
import com.inventory.inventory_management.repository.StockRepository;
//import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockService {

    private ProductRepository productRepository;
    private StockRepository stockRepository;

    public StockService(ProductRepository productRepository,
                        StockRepository stockRepository){
        this.productRepository = productRepository;
        this.stockRepository = stockRepository;
    }

    @Transactional
    public StockResponse addStock(Long productId, int quantity){
        return changeStock(productId, quantity,
                Movement.IN);
    }

    @Transactional
    public StockResponse removeStock(Long productId , int quantity){
        return changeStock(productId, quantity,
                Movement.OUT);
    }

    private StockResponse changeStock(
            Long productId, int quantity, Movement type){

        if(quantity <=0 ){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be greater than zero");
        }

        Product product =
                productRepository.findLockedById(productId)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Product Not Found"));

        int currentStock = product.getQuantiy();

        if(type == Movement.OUT && quantity > currentStock){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient Stock");
        }

        if(type == Movement.IN && quantity >  Integer.MAX_VALUE - currentStock){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,"Stock Quantity is too Large");
        }

        int updateStock = type == Movement.IN
                ? currentStock + quantity
                : currentStock - quantity;

        product.setQuantiy(updateStock);
        productRepository.save(product);

        StockMovement movement = new StockMovement();
        movement.setProduct(product);
        movement.setType(type);
        movement.setQuantity(quantity);
        movement.setCreatedAt(LocalDateTime.now());

        return toResponse(stockRepository.save(movement));
    }

    @Transactional(readOnly = true)
    public List<StockResponse> getHistory(Long productId){

        if(!productRepository.existsById(productId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,"Product Not Found");
        }

        return stockRepository
                .findByProductIdOrderByCreatedAtDesc(productId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private StockResponse toResponse(StockMovement movement){
        return new StockResponse(
                movement.getId(),
                movement.getProduct().getId(),
                movement.getType(),
                movement.getQuantity(),
                movement.getCreatedAt()
        );
    }
}
