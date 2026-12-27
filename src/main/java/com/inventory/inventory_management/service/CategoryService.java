package com.inventory.inventory_management.service;

import com.inventory.inventory_management.entity.Category;
import com.inventory.inventory_management.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;
    public CategoryService(CategoryRepository repository){
        this.repository = repository;
    }

    public Category addCategory(Category category){
        return repository.save(category);
    }

    public List<Category> getAllCategories(){
        return repository.findAll();
    }

    public Category getCategoryById(Long id){
        return repository.findById(id).
                orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "category not found"
                ));
    }

    public Category updateCategory(Long id , Category request){
        Category category = getCategoryById(id);
        category.setName(request.getName());
//        category.setProducts(request.getProducts());

        return repository.save(category);
    }

}
