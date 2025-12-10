package com.ecommerce.proyectofinal.service;

import com.ecommerce.proyectofinal.Utils.StringUtils;
import com.ecommerce.proyectofinal.entity.Product;
import com.ecommerce.proyectofinal.repository.ProductRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
   private final ProductRepository productRepository;
   private final StringUtils stringutils;


   public ProductService(ProductRepository productRepository,StringUtils stringutils ){
     this.productRepository= productRepository;
     this.stringutils=stringutils;
   }

 public Product createProduct(Product product){
   System.out.println("El producto Ingresado es:" + product);

   return this.productRepository.save(product);

    }


  public Product getProductById(Long id) {
      Optional<Product> productOptional = this.productRepository.findById(id);
      if (productOptional.isEmpty()) {
        throw new RuntimeException("Producto no encontrado con Id:" + id);

      }
      return productOptional.get();
    }

    public List<Product> findAllProducts(String name, String category) {
      if (!name.isEmpty() && !category.isEmpty()) {
        return this.productRepository.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(
            name, category);
      }

      if (!name.isEmpty()) {
        return productRepository.findByNameContainingIgnoreCase(name);
      }

      if (!category.isEmpty()) {
        return productRepository.findByCategoryContainingIgnoreCase(category);
      }

      return this.productRepository.findAll();
    }

   public Product editProductById(Long id, Product dataToEdit){
     Product product = this.getProductById(id);

     if (!stringutils.isEmpty(dataToEdit.getName())){
       product.setName(dataToEdit.getName());
     }
     return this.productRepository.save(product);
   }
   public Product deleteProductById(Long id){

     Product product=this.getProductById(id);
     this.productRepository.delete(product);
     return product;
   }
}








