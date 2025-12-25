package com.ionic.ecommerce.domain.ports.in;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import java.math.BigDecimal;

/**
 * Porta de entrada (Input Port) para casos de uso de pagamento.
 * Define as operações disponíveis para a camada de aplicação/web.
 */
public interface PaymentUseCase {
    /**
     * Inicia um novo processo de pagamento.
     *
     * @param amount O valor a ser pago.
     * @param method O método de pagamento escolhido.
     * @return O objeto Payment criado e processado.
     */
    Payment initPayment(BigDecimal amount, PaymentMethod method);
}
