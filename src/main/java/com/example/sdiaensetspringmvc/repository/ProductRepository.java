package com.example.sdiaensetspringmvc.repository;

import com.example.sdiaensetspringmvc.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Permet la recherche par mot-clé avec pagination
    Page<Product> findByNameContains(String keyword, Pageable pageable);
}
