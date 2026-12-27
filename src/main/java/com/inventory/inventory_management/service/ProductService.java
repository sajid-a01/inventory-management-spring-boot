package com.inventory.inventory_management.service;

import com.inventory.inventory_management.dto.ProductCreateRequest;
import com.inventory.inventory_management.dto.ProductRequest;
import com.inventory.inventory_management.dto.ProductResponse;
import com.inventory.inventory_management.entity.Category;
import com.inventory.inventory_management.entity.Product;
import com.inventory.inventory_management.entity.Supplier;
import com.inventory.inventory_management.exception.ProductNotFoundException;
import com.inventory.inventory_management.repository.CategoryRepository;
import com.inventory.inventory_management.repository.ProductRepository;
import com.inventory.inventory_management.repository.SupplierRepository;
//import jakarta.transaction.Transactional;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final CategoryService categoryService;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;

    public ProductService(ProductRepository repository,
                          CategoryService categoryService,
                          CategoryRepository categoryRepository,
                          SupplierRepository supplierRepository) {
        this.repository = repository;
        this.categoryService = categoryService;
        this.categoryRepository = categoryRepository;
        this.supplierRepository = supplierRepository;
    }

    @Transactional
    public ProductResponse addProduct(ProductCreateRequest request){

        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        product.setQuantiy(request.quantity());

        Product saved = repository.save(product);

        return toResponse(saved);
    }

    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public Product getProductById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request){
        Product product = getProductById(id);

        product.setName(request.name());
        product.setPrice(request.price());
//        product.setQuantiy(request.getQuantiy());

        Product saved = repository.save(product);
        return toResponse(saved);
    }

    public void deleteProduct(Long id){
        Product product = getProductById(id);
        repository.delete(product);

    }


    @Transactional
    public Product assignCategory(Long productId, Long categoryId){

        Product product = getProductById(productId);

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category Not Found"
                ));

        product.setCategory(category);
        return repository.save(product);
    }

    @Transactional
    public Product assignSupplier(Long productId, long supplierId){
        Product product = getProductById(productId);

        Supplier supplier = supplierRepository.findById(supplierId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Supplier Not Found"
                ));

        product.setSupplier(supplier);
        return repository.save(product);
    }

    public Page<Product> searchProducts(
            String name, Pageable pageable) {

        return repository.findByNameContainingIgnoreCase(
                name, pageable);
    }

    public Page<Product> getProductsByCategory(
            Long categoryId, Pageable pageable) {

        return repository.findByCategory_Id(
                categoryId, pageable);
    }

    public List<Product> getLowStockProduct(
            Integer threshold){

        if(threshold < 0){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Threshold cannot be negative ");
        }
        return repository.findByQuantiyLessThanEqual(threshold);
    }

    private ProductResponse toResponse(Product product){
        Long categoryyId = product.getCategory() == null
                ? null : product.getCategory().getId();

        Long suppllierId = product.getSupplier() == null
                ? null : product.getSupplier().getId();

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantiy(),
                categoryyId,
                suppllierId
        );
    }
}
