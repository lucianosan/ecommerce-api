package com.ionic.ecommerce.infrastructure.adapters.input.rest;

import com.ionic.ecommerce.domain.model.Product;
import com.ionic.ecommerce.domain.ports.in.ProductUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Adaptador REST para gerenciamento de produtos.
 * Expõe endpoints HTTP para operações de CRUD e consultas de produtos.
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:8100")
public class ProductRestAdapter {

    private final ProductUseCase productUseCase;

    public ProductRestAdapter(ProductUseCase productUseCase) {
        this.productUseCase = productUseCase;
    }

    /**
     * Retorna todos os produtos cadastrados.
     *
     * @return Lista de produtos.
     */
    @GetMapping
    public List<Product> getAllProducts() {
        return productUseCase.getAllProducts();
    }

    /**
     * Busca um produto pelo seu ID.
     *
     * @param id O identificador do produto.
     * @return ResponseEntity contendo o produto se encontrado, ou 404 Not Found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        return productUseCase.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Cria um novo produto no sistema.
     *
     * @param product O objeto produto a ser criado.
     * @return O produto criado.
     */
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productUseCase.createProduct(product);
    }

    /**
     * Busca produtos por categoria.
     *
     * @param category O nome da categoria.
     * @return Lista de produtos daquela categoria.
     */
    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productUseCase.getProductsByCategory(category);
    }
}
