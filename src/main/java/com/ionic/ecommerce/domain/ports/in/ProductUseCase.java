package com.ionic.ecommerce.domain.ports.in;

import com.ionic.ecommerce.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductUseCase {
    Product createProduct(Product product);
    Optional<Product> getProductById(String id);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
}
