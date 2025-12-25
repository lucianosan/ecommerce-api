package com.ionic.ecommerce.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Representa uma transação de pagamento no domínio do ecommerce.
 * Contém detalhes como valor, moeda, método escolhido e status atual.
 */
public class Payment {
    private String id;
    private BigDecimal amount;
    private String currency;
    private PaymentMethod method;
    private PaymentStatus status;
    private String transactionId;
    private LocalDateTime createdAt;

    /**
     * Construtor padrão para inicializar um novo pagamento.
     * Define a moeda como BRL e o status como PENDING por padrão.
     *
     * @param amount O valor do pagamento.
     * @param method O método de pagamento escolhido (ex: CREDIT_CARD, PIX).
     */
    public Payment(BigDecimal amount, PaymentMethod method) {
        this.amount = amount;
        this.method = method;
        this.currency = "BRL";
        this.status = PaymentStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
