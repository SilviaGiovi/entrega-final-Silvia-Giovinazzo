
package com.ecommerce.proyectofinal.controller;

import com.ecommerce.proyectofinal.entity.Product;
import com.ecommerce.proyectofinal.service.ProductService;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")

public class ProductController {

  private final ProductService productService;

  public ProductController(ProductService productService) {
    this.productService = productService;
  }

  // Crear producto
  @PostMapping
  public Product createProduct(@RequestBody Product product) {
    return this.productService.createProduct(product);
  }

  // Listar productos (opcionalmente filtrados)
  @GetMapping
  public List<Product> getAllProducts(@RequestParam(required = false,defaultValue="") String name,
      @RequestParam(required = false,defaultValue="") String category) {
    return this.productService.findAllProducts(name, category);
  }

  // Obtener producto por ID
  @GetMapping("/{id}")
  public Product getProductById(@PathVariable Long id) {
    return this.productService.getProductById(id);
  }
 @PutMapping("/{id}")
  public Product editProductById(@PathVariable Long id,@RequestBody Product dataToEdit){
    return this.productService.editProductById(id , dataToEdit);
 }
 @DeleteMapping("/{id}")
  public Product deleteProductById(@PathVariable Long id){
    return this.productService.deleteProductById(id);
 }


}
