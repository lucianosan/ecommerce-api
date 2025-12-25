package com.ionic.ecommerce.infrastructure.adapters.input.rest;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import com.ionic.ecommerce.domain.model.Product;
import com.ionic.ecommerce.domain.ports.in.PaymentUseCase;
import com.ionic.ecommerce.domain.ports.in.ProductUseCase;
import com.ionic.ecommerce.infrastructure.adapters.input.rest.dto.CheckoutRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Optional;

@RestController
@RequestMapping("/api/checkout")
@CrossOrigin(origins = "http://localhost:8100")
public class CheckoutController {

    private final PaymentUseCase paymentUseCase;
    private final ProductUseCase productUseCase;

    public CheckoutController(PaymentUseCase paymentUseCase, ProductUseCase productUseCase) {
        this.paymentUseCase = paymentUseCase;
        this.productUseCase = productUseCase;
    }

    @PostMapping
    public ResponseEntity<Payment> checkout(@RequestBody CheckoutRequest request) {
        BigDecimal totalAmount = BigDecimal.ZERO;

        // Calcular o total baseando-se nos produtos do banco
        for (var item : request.getItems()) {
            Optional<Product> productOpt = productUseCase.getProductById(item.getProductId());
            if (productOpt.isPresent()) {
                Product product = productOpt.get();
                BigDecimal price = product.getDiscountPrice() != null ? product.getDiscountPrice() : product.getPrice();
                totalAmount = totalAmount.add(price.multiply(BigDecimal.valueOf(item.getQuantity())));
            } else {
                return ResponseEntity.badRequest().build(); // Produto não encontrado
            }
        }

        try {
            PaymentMethod method = PaymentMethod.valueOf(request.getPaymentMethod().toUpperCase());
            Payment payment = paymentUseCase.initPayment(totalAmount, method);
            return ResponseEntity.ok(payment);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build(); // Método inválido
        }
    }
}
