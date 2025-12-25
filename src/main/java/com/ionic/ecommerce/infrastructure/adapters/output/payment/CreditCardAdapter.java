package com.ionic.ecommerce.infrastructure.adapters.output.payment;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import com.ionic.ecommerce.domain.model.PaymentStatus;
import com.ionic.ecommerce.domain.ports.out.PaymentGatewayPort;
import org.springframework.stereotype.Component;

import java.util.UUID;

//@Component
public class CreditCardAdapter implements PaymentGatewayPort {

    @Override
    public Payment processPayment(Payment payment) {
        // Simulation of a direct credit card processor
        System.out.println("Processing Credit Card payment for amount: " + payment.getAmount());
        
        payment.setTransactionId("CC-" + UUID.randomUUID().toString());
        payment.setStatus(PaymentStatus.APPROVED);
        
        return payment;
    }

    @Override
    public boolean supports(String paymentMethod) {
        return PaymentMethod.CREDIT_CARD.name().equals(paymentMethod);
    }
}
