// ProductRepository.java
package com.example.pms.repository;

import com.example.pms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}