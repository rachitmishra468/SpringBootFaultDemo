package com.example.resilience.Foult.repository;

import com.example.resilience.Foult.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

