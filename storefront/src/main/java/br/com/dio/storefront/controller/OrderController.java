package br.com.dio.storefront.controller;

import org.springframework.web.bind.annotation.*;

import br.com.dio.storefront.dto.OrderDTO;
import br.com.dio.storefront.producer.OrderSender;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderSender orderSender;

    public OrderController(OrderSender orderSender) {
        this.orderSender = orderSender;
    }

    @PostMapping
    public String createOrder(@RequestBody OrderDTO order) {
        orderSender.sendOrder(order);
        return "Pedido enviado!";
    }
}

