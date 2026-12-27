package com.inventory.inventory_management.controller;

import com.inventory.inventory_management.entity.Supplier;
import com.inventory.inventory_management.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService service;
    public SupplierController(SupplierService service){
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Supplier addSupplier(
            @Valid @RequestBody Supplier supplier){

        return service.addSupplier(supplier);
    }

    @GetMapping
    public List<Supplier> getAllSupplier(){
        return service.getAllSupplier();
    }

    @GetMapping("/{id}")
    public Supplier getSupplierById(@PathVariable Long id){
        return service.getSupplierById(id);
    }

    @PutMapping("/{id}")
    public Supplier updateSupplier(
            @PathVariable Long id,
            @Valid @RequestBody Supplier supplier){
        return service.updateSupplier(id, supplier);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSupplier(@PathVariable Long id){
        service.deleteSupplier(id);
    }

}
