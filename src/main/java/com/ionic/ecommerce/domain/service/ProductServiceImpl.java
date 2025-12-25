package com.ionic.ecommerce.domain.service;

import com.ionic.ecommerce.domain.model.Product;
import com.ionic.ecommerce.domain.ports.in.ProductUseCase;
import com.ionic.ecommerce.domain.ports.out.ProductRepositoryPort;
import java.util.List;
import java.util.Optional;

public class ProductServiceImpl implements ProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public ProductServiceImpl(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Product createProduct(Product product) {
        return productRepositoryPort.save(product);
    }

    @Override
    public Optional<Product> getProductById(String id) {
        return productRepositoryPort.findById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepositoryPort.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepositoryPort.findByCategory(category);
    }
}
