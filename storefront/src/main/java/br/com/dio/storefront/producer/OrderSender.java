package br.com.dio.storefront.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import br.com.dio.storefront.dto.OrderDTO;

@Component
public class OrderSender {

    private final RabbitTemplate rabbitTemplate;

    public OrderSender(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendOrder(OrderDTO order) {
        rabbitTemplate.convertAndSend("orders.exchange", "orders.new", order);
        System.out.println("🛒 Pedido enviado para o warehouse: " + order);
    }
}

