package com.ionic.ecommerce.domain.service;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import com.ionic.ecommerce.domain.ports.in.PaymentUseCase;
import com.ionic.ecommerce.domain.ports.out.PaymentGatewayPort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Implementação do caso de uso de pagamentos.
 * Responsável por selecionar o gateway apropriado e iniciar a transação.
 */
@Service
public class PaymentServiceImpl implements PaymentUseCase {

    private final List<PaymentGatewayPort> gatewayList;

    /**
     * Injeta a lista de gateways disponíveis (adaptadores).
     * O Spring injeta automaticamente todos os beans que implementam PaymentGatewayPort.
     *
     * @param gatewayList Lista de adaptadores de pagamento.
     */
    public PaymentServiceImpl(List<PaymentGatewayPort> gatewayList) {
        this.gatewayList = gatewayList;
    }

    /**
     * Inicia um pagamento localizando o adaptador correto para o método escolhido.
     *
     * @param amount O valor a ser pago.
     * @param method O método de pagamento (ex: PAYPAL, CREDIT_CARD).
     * @return O objeto Payment atualizado com status e ID da transação.
     * @throws IllegalArgumentException Se o método de pagamento não for suportado.
     */
    @Override
    public Payment initPayment(BigDecimal amount, PaymentMethod method) {
        Payment payment = new Payment(amount, method);
        
        PaymentGatewayPort gateway = gatewayList.stream()
            .filter(g -> g.supports(method.name()))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Método de pagamento não suportado: " + method));
            
        return gateway.processPayment(payment);
    }
}
