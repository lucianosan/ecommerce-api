package com.ionic.ecommerce.infrastructure.adapters.output.payment;

import com.ionic.ecommerce.domain.model.Payment;
import com.ionic.ecommerce.domain.model.PaymentMethod;
import com.ionic.ecommerce.domain.model.PaymentStatus;
import com.ionic.ecommerce.domain.ports.out.PaymentGatewayPort;
import com.ionic.ecommerce.infrastructure.config.GatewayConfig;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Adaptador que comunica com o microsserviço externo de Gateway de Pagamento.
 * Utiliza chamadas REST para processar transações e realizar autenticação.
 */
@Component
public class HttpPaymentGatewayAdapter implements PaymentGatewayPort {

    private final RestTemplate restTemplate;
    private final GatewayConfig gatewayConfig;

    public HttpPaymentGatewayAdapter(RestTemplateBuilder builder, GatewayConfig gatewayConfig) {
        this.restTemplate = builder.build();
        this.gatewayConfig = gatewayConfig;
    }

    /**
     * Processa o pagamento chamando a API externa.
     * 1. Realiza login para obter o token JWT.
     * 2. Envia a requisição de pagamento.
     * 3. Mapeia a resposta de volta para o domínio.
     *
     * @param payment A entidade de pagamento a ser processada.
     * @return O pagamento atualizado com o resultado da transação.
     */
    @Override
    public Payment processPayment(Payment payment) {
        try {
            // 1. Autenticar para obter o Token
            String token = login();

            // 2. Preparar a Requisição de Pagamento
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(token);

            Map<String, Object> requestBody = Map.of(
                    "amount", payment.getAmount(),
                    "currency", payment.getCurrency(),
                    "description", "Pedido Ecommerce",
                    "method", payment.getMethod().name()
            );

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            // 3. Chamar o Gateway de Pagamento
            String paymentUrl = gatewayConfig.getUrl() + "/payments";
            ResponseEntity<Map> response = restTemplate.postForEntity(paymentUrl, entity, Map.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                Map<String, Object> body = response.getBody();
                
                // Mapear resposta de volta para o domínio Payment
                if (body.get("id") != null) {
                    payment.setTransactionId(body.get("id").toString());
                }
                
                String statusStr = (String) body.get("status");
                if (statusStr != null) {
                    try {
                        payment.setStatus(PaymentStatus.valueOf(statusStr));
                    } catch (IllegalArgumentException e) {
                        // Logar erro ou usar fallback
                        System.err.println("Status desconhecido do gateway: " + statusStr);
                    }
                }
            } else {
                payment.setStatus(PaymentStatus.REJECTED);
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Tratar erro (ex: gateway indisponível)
            payment.setStatus(PaymentStatus.REJECTED); 
        }

        return payment;
    }

    /**
     * Realiza o login no serviço de gateway para obter um token JWT válido.
     *
     * @return O token JWT como String.
     * @throws RuntimeException Se o login falhar.
     */
    private String login() {
        String loginUrl = gatewayConfig.getUrl() + "/auth/login";
        Map<String, String> loginRequest = Map.of(
                "email", gatewayConfig.getUsername(),
                "password", gatewayConfig.getPassword()
        );

        ResponseEntity<Map> response = restTemplate.postForEntity(loginUrl, loginRequest, Map.class);
        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return (String) response.getBody().get("token");
        }
        throw new RuntimeException("Falha ao logar no Gateway de Pagamento");
    }

    @Override
    public boolean supports(String paymentMethod) {
        // Suporta métodos que o gateway externo suporta
        return PaymentMethod.PAYPAL.name().equals(paymentMethod) ||
               PaymentMethod.MERCADOPAGO.name().equals(paymentMethod) ||
               PaymentMethod.CREDIT_CARD.name().equals(paymentMethod);
    }
}
