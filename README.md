# 🛒 E-commerce Microservices

Projeto de estudo baseado em **arquitetura de microsserviços**, utilizando **Spring Boot**, **RabbitMQ** e **Angular**.  
A aplicação simula um pequeno fluxo de e-commerce, onde pedidos feitos no **Storefront** são enviados para o **Warehouse** para controle de estoque.

---

## ⚙️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3**
    - Spring Web
    - Spring Data JPA
    - Spring AMQP (RabbitMQ)
- **MapStruct** (conversão DTO ↔ entidades)
- **Lombok**
- **Banco em memória H2**
- **RabbitMQ**
- **Angular 18** (frontend)
- **Postman** (testes de API)

---

## 🏗️ Arquitetura


- **Storefront**: recebe pedidos dos clientes e publica mensagens no RabbitMQ.
- **Warehouse**: consome mensagens de pedidos e atualiza o estoque.
- **RabbitMQ**: faz a mediação de mensagens entre os microsserviços.

---

## 📦 Microsserviços

### 1. Storefront (`br.com.dio.storefront`)
- Exposição de API REST para criar pedidos (`/orders`).
- Publica mensagens no **RabbitMQ**.
- Frontend Angular ou HTML simples pode consumir os endpoints.

### 2. Warehouse (`br.com.dio.warehouse`)
- Consome mensagens do RabbitMQ.
- Salva produtos/pedidos no banco H2.
- Exemplo de uso do **MapStruct** para conversão entre `OrderDTO` e `Product`.

---

## 🚀 Como Executar

### 1. Subir o RabbitMQ
Se tiver Docker:
```bash
docker run -d --hostname my-rabbit --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
Se não tiver Docker, pode baixar o instalador do RabbitMQ.

Acesse o painel em:
👉 http://localhost:15672 (usuário: guest, senha: guest)
```

### 2. Executar os serviços

Na pasta storefront:
```bash
mvn spring-boot:run
```

Na pasta warehouse:
```
mvn spring-boot:run
```
### 3. Testar a API (Postman ou CURL)
   Criar Pedido (Storefront → Warehouse via RabbitMQ)
   POST http://localhost:8080/orders
   Content-Type: application/json

{
"product": "PC Intel 1.5",
"quantity": 1
}

### Log esperado no Warehouse:

📦 Pedido recebido: OrderDTO(product=PC Intel 1.5, quantity=1)
✅ Produto salvo no estoque: Product(id=1, product=PC Intel 1.5, quantity=1)

## 🎨 Frontend Angular

Rodar:
```
cd storefront
ng serve
```

Acesse: http://localhost:4200

## HTML Simples

Você também pode criar um index.html dentro de src/main/resources/static/ no Storefront para consumir os endpoints diretamente.

## 🗂️ Estrutura de Pacotes
Storefront
br.com.dio.storefront
├── controller (OrderController)
├── dto (OrderDTO)
├── producer (OrderSender)
└── config (RabbitConfig)

Warehouse
br.com.dio.warehouse
├── consumer (OrderConsumer)
├── dto (OrderDTO)
├── mapper (ProductMapper)
├── models (Product)
├── repository (ProductRepository)
└── config (RabbitConfig)

## 📌 Próximos Passos

✅ Adicionar Angular embarcado no Spring Boot (gerar jar único).

✅ Criar testes unitários (JUnit + Spring Boot Test).

🚀 Adicionar autenticação JWT.

🚀 Persistência em banco relacional real (PostgreSQL/MySQL).

## 👨‍💻 Autor

Projeto desenvolvido para fins de estudo de microsserviços com Spring Boot + RabbitMQ.
