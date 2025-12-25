package com.ionic.ecommerce.infrastructure.adapters.output.payment;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import com.ionic.ecommerce.domain.model.PaymentStatus;
import com.ionic.ecommerce.domain.ports.out.PaymentGatewayPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;

//@Component
public class MercadoPagoAdapter implements PaymentGatewayPort {

    @Value("${mercadopago.access-token:dummy-access-token}")
    private String accessToken;

    @Value("${mercadopago.public-key:dummy-public-key}")
    private String publicKey;

    @Override
    public Payment processPayment(Payment payment) {
        // TODO: Integrate with MercadoPago SDK
        // 1. Create Preference
        // 2. Return checkout URL or process direct payment
        
        System.out.println("Processing MercadoPago payment for amount: " + payment.getAmount());
        System.out.println("Using Access Token: " + accessToken);
        
        // Simulation
        payment.setTransactionId("MP-" + UUID.randomUUID().toString());
        payment.setStatus(PaymentStatus.PENDING);
        
        return payment;
    }

    @Override
    public boolean supports(String paymentMethod) {
        return PaymentMethod.MERCADOPAGO.name().equals(paymentMethod);
    }
}
