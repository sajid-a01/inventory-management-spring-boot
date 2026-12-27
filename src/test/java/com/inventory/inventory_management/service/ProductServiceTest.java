package com.inventory.inventory_management.service;


import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.exception.ProductNotFoundException;
import com.inventory.inventory_management.repository.CategoryRepository;
import com.inventory.inventory_management.repository.ProductRepository;
import com.inventory.inventory_management.repository.SupplierRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private SupplierRepository supplierRepository;

    @InjectMocks
    private ProductService service;

    @Test
    void shouldReturnProductId(){

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(new BigDecimal("65000"));
        product.setQuantiy(10);

        when(repository.findById(1L))
                .thenReturn(Optional.of(product));

        Product result = service.getProductById(1L);

        assertNotNull(result);
        assertEquals("Laptop" , result.getName());
        assertEquals(10, result.getQuantiy());

        verify(repository).findById(1L);

    }

    @Test
    void shouldThrowWhenProductNotFound(){

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ProductNotFoundException.class,
                ()-> service.getProductById(99L)
        );

        verify(repository).findById(99L);
    }

}
