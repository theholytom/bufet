package cz.cvut.fel.nss.bufetcore.notificationservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.mapping.DefaultJackson2JavaTypeMapper;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class JsonDeserializerConfig {

    @Bean
    public JsonDeserializer<?> kafkaJsonDeserializer() {
        JsonDeserializer<?> deserializer = new JsonDeserializer<>();
        DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();

        Map<String, Class<?>> idClassMapping = new HashMap<>();
        idClassMapping.put(
                "cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.OrderDto",
                cz.cvut.fel.nss.bufetcore.notificationservice.entities.OrderDto.class
        );
        typeMapper.setIdClassMapping(idClassMapping);

        deserializer.setTypeMapper(typeMapper);
        return deserializer;
    }
}