//package com.inventory.inventory_management.repository;
//
//import com.inventory.inventory_management.entity.Product;
//import jakarta.persistence.LockModeType;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Lock;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.util.Optional;
//
//public interface ProductRepository
//        extends JpaRepository<Product, Long> {
//
//    @Lock(LockModeType.PESSIMISTIC_WRITE)
//    @Query("SELECT p FROM Product p WHERE p.id = :id")
//    Optional<Product> findLockedById(@Param("id") Long id);
//}


package com.inventory.inventory_management.repository;

import com.inventory.inventory_management.entity.Product;
//import org.hibernate.query.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    @Query(
            value = "SELECT * FROM products WHERE id = :id FOR UPDATE",
            nativeQuery = true
    )
    Optional<Product> findLockedById(@Param("id") Long id);

    Page<Product> findByNameContainingIgnoreCase(
            String name, Pageable pageable);

    Page<Product> findByCategory_Id(
            Long category_Id , Pageable pageable);

    List<Product> findByQuantiyLessThanEqual(
            Integer threshold);
}
