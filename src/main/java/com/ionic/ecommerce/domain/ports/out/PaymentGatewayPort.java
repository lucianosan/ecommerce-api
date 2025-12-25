package com.ionic.ecommerce.domain.ports.out;

import com.ionic.ecommerce.domain.model.Payment;

/**
 * Porta de saída (Output Port) para comunicação com gateways de pagamento.
 * Define o contrato que os adaptadores de infraestrutura devem implementar.
 */
public interface PaymentGatewayPort {
    /**
     * Processa um pagamento através do gateway específico.
     *
     * @param payment A entidade de pagamento contendo os dados da transação.
     * @return O pagamento atualizado com o resultado do processamento.
     */
    Payment processPayment(Payment payment);

    /**
     * Verifica se este gateway suporta o método de pagamento solicitado.
     *
     * @param paymentMethod O nome do método de pagamento (ex: PAYPAL).
     * @return true se suportado, false caso contrário.
     */
    boolean supports(String paymentMethod);
}
