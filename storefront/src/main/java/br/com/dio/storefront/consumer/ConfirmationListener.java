package br.com.dio.storefront.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ConfirmationListener {

    @RabbitListener(queues = "confirmations.queue")
    public void receiveConfirmation(String confirmation) {
        System.out.println("✅ Confirmação recebida do warehouse: " + confirmation);
    }
}

