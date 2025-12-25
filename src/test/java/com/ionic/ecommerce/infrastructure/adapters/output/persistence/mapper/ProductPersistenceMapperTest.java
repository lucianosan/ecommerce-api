package com.ionic.ecommerce.infrastructure.adapters.output.persistence.mapper;

import com.ionic.ecommerce.domain.model.Product;
import com.ionic.ecommerce.infrastructure.adapters.output.persistence.entity.ProductEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ProductPersistenceMapperTest {

    private final ProductPersistenceMapper mapper = new ProductPersistenceMapper();

    @Test
    void toEntity_ShouldMapCorrectly() {
        Product product = new Product();
        product.setId("1");
        product.setName("Test");
        product.setPrice(BigDecimal.TEN);
        product.setImages(Arrays.asList("img1", "img2"));

        ProductEntity entity = mapper.toEntity(product);

        assertNotNull(entity);
        assertEquals("1", entity.getId());
        assertEquals("Test", entity.getName());
        assertEquals(BigDecimal.TEN, entity.getPrice());
        assertEquals(2, entity.getImages().size());
    }

    @Test
    void toDomain_ShouldMapCorrectly() {
        ProductEntity entity = new ProductEntity();
        entity.setId("1");
        entity.setName("Test");
        entity.setPrice(BigDecimal.TEN);
        entity.setImages(Arrays.asList("img1", "img2"));

        Product product = mapper.toDomain(entity);

        assertNotNull(product);
        assertEquals("1", product.getId());
        assertEquals("Test", product.getName());
        assertEquals(BigDecimal.TEN, product.getPrice());
        assertEquals(2, product.getImages().size());
    }
}
