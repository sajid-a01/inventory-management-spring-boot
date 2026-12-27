package com.inventory.inventory_management.controller;

import com.inventory.inventory_management.entity.Category;
import com.inventory.inventory_management.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;
    public CategoryController(CategoryService service){
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Category addCategory(@Valid @RequestBody Category category){
        return service.addCategory(category);
    }

    @GetMapping
    public List<Category> getAllCategoires(){
        return service.getAllCategories();
    }

    @GetMapping("/{id}")
    public Category getCategoryById( @PathVariable Long id){
        return service.getCategoryById(id);
    }

    @PutMapping("/{id}")
    public Category updateCategory(
            @PathVariable Long id,
            @RequestBody Category category){
        return service.updateCategory(id , category);
    }
}
