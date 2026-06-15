package com.example.task02.repository;

import com.example.task02.entity.ProductEnitity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<ProductEnitity, Long> {
}
