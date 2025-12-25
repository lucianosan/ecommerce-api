package com.ionic.ecommerce.infrastructure.adapters.output.persistence.mapper;

import com.ionic.ecommerce.domain.model.Product;
import com.ionic.ecommerce.infrastructure.adapters.output.persistence.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductPersistenceMapper {

    public ProductEntity toEntity(Product product) {
        if (product == null) return null;
        ProductEntity entity = new ProductEntity();
        entity.setId(product.getId());
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPrice(product.getPrice());
        entity.setDiscountPrice(product.getDiscountPrice());
        entity.setCategory(product.getCategory());
        entity.setImages(product.getImages());
        entity.setRating(product.getRating());
        entity.setReviewsCount(product.getReviewsCount());
        entity.setInStock(product.getInStock());
        return entity;
    }

    public Product toDomain(ProductEntity entity) {
        if (entity == null) return null;
        Product product = new Product();
        product.setId(entity.getId());
        product.setName(entity.getName());
        product.setDescription(entity.getDescription());
        product.setPrice(entity.getPrice());
        product.setDiscountPrice(entity.getDiscountPrice());
        product.setCategory(entity.getCategory());
        product.setImages(entity.getImages());
        product.setRating(entity.getRating());
        product.setReviewsCount(entity.getReviewsCount());
        product.setInStock(entity.getInStock());
        return product;
    }
}
