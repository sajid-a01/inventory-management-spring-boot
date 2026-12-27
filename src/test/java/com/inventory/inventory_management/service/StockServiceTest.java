package com.inventory.inventory_management.service;

import com.inventory.inventory_management.dto.StockResponse;
import com.inventory.inventory_management.entity.Movement;
import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.entity.StockMovement;
import com.inventory.inventory_management.repository.ProductRepository;
import com.inventory.inventory_management.repository.StockRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

//import static jdk.jfr.internal.jfc.model.Constraint.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StockServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private StockRepository movementRepository;

    @InjectMocks
    private StockService stockService;

    @Test
    void shouldAddStocks(){

        Product product = new Product();
        product.setQuantiy(10);

        when(productRepository.findLockedById(1L))
                .thenReturn(Optional.of(product));

        when(movementRepository.save(any(StockMovement.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0));

        StockResponse result = stockService.addStock(1L, 5);

        assertEquals(15, product.getQuantiy());
        assertEquals(Movement.IN, result.type());
        assertEquals(5, result.quantiy());

        verify(productRepository).save(product);

        verify(movementRepository).save(any(StockMovement.class));
    }

    @Test
    void shouldRemoveStock(){

        Product product = new Product();
        product.setQuantiy(10);

        when(productRepository.findLockedById(1L))
                .thenReturn(Optional.of(product));

        when(movementRepository.save(any(StockMovement.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0));

        StockResponse result = stockService.removeStock(1L,3);

        assertEquals(7,product.getQuantiy());
        assertEquals(Movement.OUT, result.type());

        verify(movementRepository).save(any(StockMovement.class));
    }

        @Test
void shouldRejectInsufficientStock(){

        Product product = new Product();
        product.setQuantiy(10);

        when(productRepository.findLockedById(1L))
                .thenReturn(Optional.of(product));

        assertThrows(
                ResponseStatusException.class,
                () -> stockService.removeStock(1L, 20)
        );

        assertEquals(10, product.getQuantiy());

        verify(productRepository, never()).save(any());
        verify(movementRepository , never()).save(any());
    }
}
