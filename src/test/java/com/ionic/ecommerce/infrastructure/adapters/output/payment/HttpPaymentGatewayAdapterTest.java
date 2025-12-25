package com.ionic.ecommerce.infrastructure.adapters.output.payment;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import com.ionic.ecommerce.domain.model.PaymentStatus;
import com.ionic.ecommerce.infrastructure.config.GatewayConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HttpPaymentGatewayAdapterTest {

    @Mock
    private RestTemplateBuilder restTemplateBuilder;

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private GatewayConfig gatewayConfig;

    private HttpPaymentGatewayAdapter adapter;

    @BeforeEach
    void setUp() {
        when(restTemplateBuilder.build()).thenReturn(restTemplate);
        when(gatewayConfig.getUrl()).thenReturn("http://localhost:8081/api");
        when(gatewayConfig.getUsername()).thenReturn("user");
        when(gatewayConfig.getPassword()).thenReturn("pass");
        
        adapter = new HttpPaymentGatewayAdapter(restTemplateBuilder, gatewayConfig);
    }

    @Test
    void deveProcessarPagamentoComSucesso() {
        // Arrange
        Payment payment = new Payment(new BigDecimal("100.00"), PaymentMethod.PAYPAL);
        
        // Mock Login
        Map<String, String> loginResponse = Map.of("token", "fake-jwt-token");
        when(restTemplate.postForEntity(eq("http://localhost:8081/api/auth/login"), any(), eq(Map.class)))
                .thenReturn(new ResponseEntity<>(loginResponse, HttpStatus.OK));

        // Mock Payment
        Map<String, Object> paymentResponse = Map.of(
                "id", "TRANS-123",
                "status", "APPROVED"
        );
        when(restTemplate.postForEntity(eq("http://localhost:8081/api/payments"), any(HttpEntity.class), eq(Map.class)))
                .thenReturn(new ResponseEntity<>(paymentResponse, HttpStatus.OK));

        // Act
        Payment result = adapter.processPayment(payment);

        // Assert
        assertEquals("TRANS-123", result.getTransactionId());
        assertEquals(PaymentStatus.APPROVED, result.getStatus());
        verify(restTemplate, times(2)).postForEntity(anyString(), any(), eq(Map.class));
    }

    @Test
    void deveRejeitarPagamentoQuandoLoginFalhar() {
        // Arrange
        Payment payment = new Payment(new BigDecimal("100.00"), PaymentMethod.PAYPAL);
        
        // Mock Login Failure
        when(restTemplate.postForEntity(eq("http://localhost:8081/api/auth/login"), any(), eq(Map.class)))
                .thenThrow(new RuntimeException("Login failed"));

        // Act
        Payment result = adapter.processPayment(payment);

        // Assert
        assertEquals(PaymentStatus.REJECTED, result.getStatus());
    }

    @Test
    void deveRejeitarPagamentoQuandoGatewayRetornarErro() {
        // Arrange
        Payment payment = new Payment(new BigDecimal("100.00"), PaymentMethod.PAYPAL);

        // Mock Login Success
        Map<String, String> loginResponse = Map.of("token", "fake-jwt-token");
        when(restTemplate.postForEntity(eq("http://localhost:8081/api/auth/login"), any(), eq(Map.class)))
                .thenReturn(new ResponseEntity<>(loginResponse, HttpStatus.OK));

        // Mock Payment Failure (500 Error)
        when(restTemplate.postForEntity(eq("http://localhost:8081/api/payments"), any(HttpEntity.class), eq(Map.class)))
                .thenReturn(new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR));

        // Act
        Payment result = adapter.processPayment(payment);

        // Assert
        assertEquals(PaymentStatus.REJECTED, result.getStatus());
    }
}
