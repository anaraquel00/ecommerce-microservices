package br.com.dio.warehouse.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableRabbit
public class RabbitConfig {

    // Conversor JSON
    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(org.springframework.amqp.rabbit.connection.ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter());
        return template;
    }

    // --- Orders (entrada) ---
    @Bean
    public TopicExchange ordersExchange() {
        return new TopicExchange("orders.exchange");
    }

    @Bean
    public Queue ordersQueue() {
        return new Queue("orders.queue", true);
    }

    @Bean
    public Binding ordersBinding(Queue ordersQueue, TopicExchange ordersExchange) {
        return BindingBuilder.bind(ordersQueue).to(ordersExchange).with("orders.#");
    }

    // --- Confirmations (saída) ---
    @Bean
    public TopicExchange confirmationsExchange() {
        return new TopicExchange("confirmations.exchange");
    }

    @Bean
    public Queue confirmationsQueue() {
        return new Queue("confirmations.queue", true);
    }

    @Bean
    public Binding confirmationsBinding(Queue confirmationsQueue, TopicExchange confirmationsExchange) {
        return BindingBuilder.bind(confirmationsQueue).to(confirmationsExchange).with("confirmations.#");
    }
}



