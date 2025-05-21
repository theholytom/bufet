package cz.cvut.fel.nss.bufetcore.notificationservice;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaListeners {

    @KafkaListener(topics = "topic", groupId = "groupid")
    public void listener(String data) {
        // TODO - create notification based on kafka topic and call notification service
    }
}
