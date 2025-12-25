package com.ionic.ecommerce.infrastructure.adapters.input.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ionic.ecommerce.domain.model.Product;
import com.ionic.ecommerce.domain.ports.in.ProductUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.security.test.context.support.WithMockUser;

@WebMvcTest(ProductRestAdapter.class)
class ProductRestAdapterTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductUseCase productUseCase;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser
    void getAllProducts_ShouldReturnList() throws Exception {
        Product p1 = new Product();
        p1.setId("1");
        p1.setName("P1");
        
        when(productUseCase.getAllProducts()).thenReturn(Arrays.asList(p1));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("1"))
                .andExpect(jsonPath("$[0].name").value("P1"));
    }

    @Test
    @WithMockUser
    void getProductById_ShouldReturnProduct_WhenFound() throws Exception {
        Product p1 = new Product();
        p1.setId("1");
        p1.setName("P1");

        when(productUseCase.getProductById("1")).thenReturn(Optional.of(p1));

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"));
    }

    @Test
    @WithMockUser
    void getProductById_ShouldReturn404_WhenNotFound() throws Exception {
        when(productUseCase.getProductById("99")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"USER", "ADMIN"})
    void createProduct_ShouldReturnCreatedProduct() throws Exception {
        Product p1 = new Product();
        p1.setName("New Product");
        p1.setPrice(BigDecimal.TEN);
        p1.setCategory("Test");

        Product saved = new Product();
        saved.setId("100");
        saved.setName("New Product");
        saved.setPrice(BigDecimal.TEN);
        saved.setCategory("Test");

        when(productUseCase.createProduct(any(Product.class))).thenReturn(saved);

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(p1))
                .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("100"));
    }
}
