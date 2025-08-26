package cz.cvut.fel.nss.bufetcore.orderservice.services;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.NewOrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public String createOrder(NewOrderRequest newOrderRequest) {
        // process order creation

        kafkaTemplate.send("order-created", "new order created, it contains: " + newOrderRequest.orderContent());
        return "order created and message sent via kafka";
    }
}
