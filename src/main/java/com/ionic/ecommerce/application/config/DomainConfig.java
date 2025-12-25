package com.ionic.ecommerce.application.config;

import com.ionic.ecommerce.domain.ports.out.ProductRepositoryPort;
import com.ionic.ecommerce.domain.service.ProductServiceImpl;
import com.ionic.ecommerce.domain.ports.in.ProductUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração de injeção de dependência para os serviços de domínio.
 * Isola a camada de domínio do framework Spring.
 */
@Configuration
public class DomainConfig {

    @Bean
    public ProductUseCase productUseCase(ProductRepositoryPort productRepositoryPort) {
        return new ProductServiceImpl(productRepositoryPort);
    }
}
