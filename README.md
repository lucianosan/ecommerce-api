# Ecommerce API

API Backend para plataforma de comércio eletrônico, construída com Java, Spring Boot e seguindo os princípios da Arquitetura Hexagonal.

Este projeto integra-se a um microsserviço dedicado de Gateway de Pagamentos.

## 🚀 Tecnologias

*   **Java 17**
*   **Spring Boot 3.4.1**
*   **PostgreSQL** (Banco de dados relacional)
*   **JUnit 5 & Mockito** (Testes automatizados)
*   **Maven** (Gerenciamento de dependências)

## 🏗️ Arquitetura

O projeto segue a **Arquitetura Hexagonal (Ports and Adapters)** para garantir desacoplamento e testabilidade:

*   **Domain**: Contém as entidades (`Product`, `Payment`) e regras de negócio.
*   **Ports**: Interfaces que definem as entradas (`UseCase`) e saídas (`Repository`, `Gateway`) do domínio.
*   **Adapters**: Implementações concretas das portas (Rest Controllers, JPA Repositories, Clientes HTTP).
*   **Application**: Configurações e injeção de dependência.

### Integração de Pagamentos

O sistema de pagamentos foi migrado de adaptadores locais para uma integração via API REST com o microsserviço `payment-gateway`.

*   **Adaptador**: `HttpPaymentGatewayAdapter`
*   **Comunicação**: HTTP POST (JSON)
*   **Segurança**: Autenticação via Token JWT (Login automático no gateway)

## ⚙️ Configuração

### Pré-requisitos

1.  O microsserviço **payment-gateway** deve estar rodando na porta `8081`.
2.  PostgreSQL rodando (ou configure H2 para testes).

### Variáveis de Ambiente

Configure o arquivo `application.properties` ou use variáveis de ambiente:

```properties
# Banco de Dados
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce_db
spring.datasource.username=postgres
spring.datasource.password=postgres

# Integração com Payment Gateway
payment-gateway.url=http://localhost:8081/api
payment-gateway.username=user@example.com
payment-gateway.password=password
```

## ▶️ Como Executar

1.  **Compile o projeto:**
    ```bash
    mvn clean install
    ```

2.  **Execute a aplicação:**
    ```bash
    mvn spring-boot:run
    ```

A API estará disponível em `http://localhost:8080`.

## 🧪 Testes

Para executar os testes unitários (incluindo a validação da integração com o gateway):

```bash
mvn test
```

## 📝 Documentação da API

A documentação OpenAPI (Swagger) pode ser acessada em:
`http://localhost:8080/swagger-ui.html` (se habilitado)
