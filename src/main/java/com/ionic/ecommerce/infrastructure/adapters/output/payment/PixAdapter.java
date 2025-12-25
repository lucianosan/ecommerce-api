package com.ionic.ecommerce.infrastructure.adapters.output.payment;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import com.ionic.ecommerce.domain.model.PaymentStatus;
import com.ionic.ecommerce.domain.ports.out.PaymentGatewayPort;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PixAdapter implements PaymentGatewayPort {

    @Override
    public Payment processPayment(Payment payment) {
        // Simulation of PIX generation
        System.out.println("Generating PIX QrCode for amount: " + payment.getAmount());
        
        payment.setTransactionId("PIX-" + UUID.randomUUID().toString());
        payment.setStatus(PaymentStatus.PENDING);
        
        return payment;
    }

    @Override
    public boolean supports(String paymentMethod) {
        return PaymentMethod.PIX.name().equals(paymentMethod);
    }
}
