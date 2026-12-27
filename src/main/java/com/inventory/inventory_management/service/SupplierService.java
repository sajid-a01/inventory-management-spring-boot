package com.inventory.inventory_management.service;

import com.inventory.inventory_management.entity.Supplier;
import com.inventory.inventory_management.repository.SupplierRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository repository;

    public SupplierService(SupplierRepository repository){
        this.repository = repository;
    }

    public Supplier addSupplier(Supplier supplier){
        return repository.save(supplier);
    }

    public List<Supplier> getAllSupplier(){
        return repository.findAll();
    }

    public Supplier getSupplierById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Supplier Not Found"
                ));
    }

    public Supplier updateSupplier(long id , Supplier request){
        Supplier supplier = getSupplierById(id);

        supplier.setName(request.getName());
        supplier.setEmail(request.getEmail());
        supplier.setPhone(request.getPhone());

        return repository.save( supplier);
    }

    public void deleteSupplier(Long id){
        Supplier supplier = getSupplierById(id);

        try{
            repository.delete(supplier);
            repository.flush();
        }catch (
                org.springframework.dao.DataIntegrityViolationException ex){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Supplier is Assigned to a product");
        }
    }
}
