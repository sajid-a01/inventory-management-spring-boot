package com.inventory.inventory_management.controller;

import com.inventory.inventory_management.dto.ProductCreateRequest;
import com.inventory.inventory_management.dto.ProductRequest;
import com.inventory.inventory_management.dto.ProductResponse;
import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse addProduct(
            @Valid @RequestBody ProductCreateRequest request){
        return service.addProduct(request);
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return  service.getProductById(id);
    }

    @PutMapping("/{id}")
    public ProductResponse updateProduct(@PathVariable Long id,
                                 @Valid @RequestBody ProductRequest request){
        return service.updateProduct(id , request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id){
        service.deleteProduct(id);
    }

    @PutMapping("/{productId}/category/{categoryId}")
    public Product assignCategory(
            @PathVariable Long productId,
            @PathVariable Long categoryId){

        return service.assignCategory(productId, categoryId);
    }

    @PutMapping("/{productId}/supplier/{supplierId}")
    public Product assignSupplier(
            @PathVariable Long productId,
            @PathVariable Long supplierId){
        return service.assignSupplier(productId, supplierId);
    }

    @GetMapping("/search")
    public Page<Product> searchProduct(
            @RequestParam String name,
            @PageableDefault(size = 10 , sort = "name")
            Pageable pageable){

        return service.searchProducts(name , pageable);
    }

    @GetMapping("/category/{categoryId}")
    public Page<Product> getProductsByCategory(
            @PathVariable Long categoryId,
            @PageableDefault(size = 10, sort = "name")
            Pageable pageable) {

        return service.getProductsByCategory(
                categoryId, pageable);
    }

    @GetMapping("/low-stock")
    public  List<Product> getLowStockProducts(
            @RequestParam(defaultValue = "5")
            Integer threshold){

        return service.getLowStockProduct(threshold);
    }


}
