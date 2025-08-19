package br.com.dio.warehouse.consumer;

import br.com.dio.warehouse.dto.OrderDTO;
import br.com.dio.warehouse.mapper.ProductMapper;
import br.com.dio.warehouse.models.Product;
import br.com.dio.warehouse.repository.ProductRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderListener {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public OrderListener(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @RabbitListener(queues = "orders.queue")
    public void processOrder(OrderDTO order) {
        System.out.println("📦 Pedido recebido: " + order);

        Product product = mapper.toEntity(order);
        repository.save(product);

        System.out.println("✅ Produto salvo no estoque: " + product);
    }
}


