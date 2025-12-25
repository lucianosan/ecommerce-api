package com.ionic.ecommerce.domain.service;

import com.ionic.ecommerce.domain.model.Product;
import com.ionic.ecommerce.domain.ports.out.ProductRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepositoryPort productRepositoryPort;

    private ProductServiceImpl productService;

    @BeforeEach
    void setUp() {
        productService = new ProductServiceImpl(productRepositoryPort);
    }

    @Test
    void createProduct_ShouldReturnSavedProduct() {
        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(BigDecimal.TEN);

        when(productRepositoryPort.save(any(Product.class))).thenReturn(product);

        Product result = productService.createProduct(product);

        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        verify(productRepositoryPort, times(1)).save(product);
    }

    @Test
    void getProductById_ShouldReturnProduct_WhenFound() {
        String id = "123";
        Product product = new Product();
        product.setId(id);
        
        when(productRepositoryPort.findById(id)).thenReturn(Optional.of(product));

        Optional<Product> result = productService.getProductById(id);

        assertTrue(result.isPresent());
        assertEquals(id, result.get().getId());
    }

    @Test
    void getAllProducts_ShouldReturnList() {
        List<Product> products = Arrays.asList(new Product(), new Product());
        when(productRepositoryPort.findAll()).thenReturn(products);

        List<Product> result = productService.getAllProducts();

        assertEquals(2, result.size());
    }

    @Test
    void getProductsByCategory_ShouldReturnFilteredList() {
        String category = "Electronics";
        List<Product> products = Arrays.asList(new Product());
        when(productRepositoryPort.findByCategory(category)).thenReturn(products);

        List<Product> result = productService.getProductsByCategory(category);

        assertEquals(1, result.size());
        verify(productRepositoryPort).findByCategory(category);
    }
}
