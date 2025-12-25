package com.ionic.ecommerce.infrastructure.adapters.output.persistence;

import com.ionic.ecommerce.domain.model.Product;
import com.ionic.ecommerce.domain.ports.out.ProductRepositoryPort;
import com.ionic.ecommerce.infrastructure.adapters.output.persistence.entity.ProductEntity;
import com.ionic.ecommerce.infrastructure.adapters.output.persistence.mapper.ProductPersistenceMapper;
import com.ionic.ecommerce.infrastructure.adapters.output.persistence.repository.SpringDataProductRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador de persistência para Produtos.
 * Implementa a porta de saída do domínio utilizando Spring Data JPA.
 */
@Component
public class ProductPersistenceAdapter implements ProductRepositoryPort {

    private final SpringDataProductRepository productRepository;
    private final ProductPersistenceMapper mapper;

    public ProductPersistenceAdapter(SpringDataProductRepository productRepository, ProductPersistenceMapper mapper) {
        this.productRepository = productRepository;
        this.mapper = mapper;
    }

    /**
     * Salva um produto no banco de dados.
     * Converte o modelo de domínio para entidade JPA antes de salvar.
     *
     * @param product O produto a ser salvo.
     * @return O produto salvo e convertido de volta para o modelo de domínio.
     */
    @Override
    public Product save(Product product) {
        ProductEntity entity = mapper.toEntity(product);
        ProductEntity savedEntity = productRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Product> findById(String id) {
        return productRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
