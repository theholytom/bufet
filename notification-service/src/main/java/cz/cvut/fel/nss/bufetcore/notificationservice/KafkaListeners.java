package cz.cvut.fel.nss.bufetcore.notificationservice;

import cz.cvut.fel.nss.bufetcore.notificationservice.entities.OrderDto;
import cz.cvut.fel.nss.bufetcore.notificationservice.services.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaListeners {

    @Autowired
    private NotificationService notificationService;

    @KafkaListener(topics = "order-created", groupId = "groupid")
    public void listener(OrderDto order) {
        notificationService.OrderCreated(order);
        System.out.println("email about order " + order.id() + " was sent");
        // TODO - create notification based on kafka topic and call notification service
    }
}
