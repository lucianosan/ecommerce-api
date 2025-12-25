package com.ionic.ecommerce.infrastructure.adapters.output.payment;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import com.ionic.ecommerce.domain.model.PaymentStatus;
import com.ionic.ecommerce.domain.ports.out.PaymentGatewayPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;

//@Component
public class PayPalAdapter implements PaymentGatewayPort {

    @Value("${paypal.client-id:sandbox-client-id}")
    private String clientId;

    @Value("${paypal.client-secret:sandbox-client-secret}")
    private String clientSecret;

    @Value("${paypal.mode:sandbox}")
    private String mode;

    @Override
    public Payment processPayment(Payment payment) {
        // TODO: Integrate with PayPal SDK
        // 1. Create Order Request
        // 2. Call PayPal API
        // 3. Return payment info (e.g. approval link)
        
        System.out.println("Processing PayPal payment for amount: " + payment.getAmount());
        System.out.println("Using Client ID: " + clientId);
        
        // Simulation
        payment.setTransactionId("PAYPAL-" + UUID.randomUUID().toString());
        payment.setStatus(PaymentStatus.PENDING); // PayPal usually waits for user approval
        
        return payment;
    }

    @Override
    public boolean supports(String paymentMethod) {
        return PaymentMethod.PAYPAL.name().equals(paymentMethod);
    }
}
