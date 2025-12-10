package com.ecommerce.proyectofinal.repository;

import com.ecommerce.proyectofinal.entity.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository


public interface ProductRepository extends JpaRepository<Product, Long> {

  // Métodos de filtrado opcionales
  List<Product> findByNameContainingIgnoreCase(String name);

  List<Product> findByCategoryContainingIgnoreCase(String category);

  List<Product> findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(
      String name,
      String category
  );
}




