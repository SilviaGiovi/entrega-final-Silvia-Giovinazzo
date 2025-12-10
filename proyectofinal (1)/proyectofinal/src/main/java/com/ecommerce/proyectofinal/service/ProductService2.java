
package com.ecommerce.proyectofinal.service;

import com.ecommerce.proyectofinal.entity.Product;
import com.ecommerce.proyectofinal.repository.ProductRepository2;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService2 {

  private final ProductRepository2 productRepository;

  public ProductService2(ProductRepository2 productRepository) {
    this.productRepository = productRepository;
  }

  // Crear producto
  public Product createProduct(Product product) {
    return this.productRepository.save(product);
  }

  // Obtener producto por ID
  public Product getProductById(Long id) {
    return this.productRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Producto no encontrado con Id: " + id));
  }

  // Listar todos los productos (con filtros opcionales)
  public List<Product> findAllProducts(String name, String category) {
    if ((name == null || name.isEmpty()) && (category == null || category.isEmpty())) {
      return this.productRepository.findAll();
    }

    if (name != null && !name.isEmpty() && category != null && !category.isEmpty()) {
      return productRepository.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(name, category);
    }

    if (name != null && !name.isEmpty()) {
      return productRepository.findByNameContainingIgnoreCase(name);
    }

    return productRepository.findByCategoryContainingIgnoreCase(category);

  }

  // Actualizar producto
  public Product updateProduct(Long id, Product updatedProduct) {
    Product existingProduct = getProductById(id);

    existingProduct.setName(updatedProduct.getName());
    existingProduct.setDescription(updatedProduct.getDescription());
    existingProduct.setPrice(updatedProduct.getPrice());
    existingProduct.setCategory(updatedProduct.getCategory());
    existingProduct.setStock(updatedProduct.getStock());

    return productRepository.save(existingProduct);
  }

  // Borrar producto
  public void deleteProduct(Long id) {
    Product existingProduct = getProductById(id);
    productRepository.delete(existingProduct);
  }
}
