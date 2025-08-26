package cz.cvut.fel.nss.bufetcore.orderservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic createOrderTopic() {
        return TopicBuilder.name("order-created").build();
    }

    @Bean
    public NewTopic deleteOrderTopic() {
        return TopicBuilder.name("order-deleted").build();
    }

    @Bean
    public NewTopic cancelOrderTopic() {
        return TopicBuilder.name("order-canceled").build();
    }
}
