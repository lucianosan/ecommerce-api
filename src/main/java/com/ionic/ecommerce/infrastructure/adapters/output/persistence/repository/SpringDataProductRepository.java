package com.ionic.ecommerce.infrastructure.adapters.output.persistence.repository;

import com.ionic.ecommerce.infrastructure.adapters.output.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringDataProductRepository extends JpaRepository<ProductEntity, String> {
    List<ProductEntity> findByCategory(String category);
}
