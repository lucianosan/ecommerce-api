package com.ionic.ecommerce.domain.model;

import java.math.BigDecimal;
import java.util.List;

/**
 * Entidade que representa um Produto no catálogo do ecommerce.
 */
public class Product {
    
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal discountPrice;
    private String category;
    private List<String> images;
    private Double rating;
    private Integer reviewsCount;
    private Boolean inStock;

    public Product() {}

    /**
     * Construtor completo do Produto.
     *
     * @param id Identificador único.
     * @param name Nome do produto.
     * @param description Descrição detalhada.
     * @param price Preço original.
     * @param discountPrice Preço com desconto (opcional).
     * @param category Categoria do produto.
     * @param images Lista de URLs de imagens.
     * @param rating Avaliação média (0-5).
     * @param reviewsCount Número de avaliações.
     * @param inStock Indicador de disponibilidade em estoque.
     */
    public Product(String id, String name, String description, BigDecimal price, BigDecimal discountPrice, String category, List<String> images, Double rating, Integer reviewsCount, Boolean inStock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.discountPrice = discountPrice;
        this.category = category;
        this.images = images;
        this.rating = rating;
        this.reviewsCount = reviewsCount;
        this.inStock = inStock;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public BigDecimal getDiscountPrice() { return discountPrice; }
    public void setDiscountPrice(BigDecimal discountPrice) { this.discountPrice = discountPrice; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public List<String> getImages() { return images; }
    public void setImages(List<String> images) { this.images = images; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Integer getReviewsCount() { return reviewsCount; }
    public void setReviewsCount(Integer reviewsCount) { this.reviewsCount = reviewsCount; }

    public Boolean getInStock() { return inStock; }
    public void setInStock(Boolean inStock) { this.inStock = inStock; }
}
