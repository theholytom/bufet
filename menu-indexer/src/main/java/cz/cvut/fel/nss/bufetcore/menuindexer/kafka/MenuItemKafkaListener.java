package cz.cvut.fel.nss.bufetcore.menuindexer.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import cz.cvut.fel.nss.bufetcore.menuindexer.elastic.MenuItemElasticsearchRepository;
import cz.cvut.fel.nss.bufetcore.menuindexer.model.MenuItemDocument;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MenuItemKafkaListener {

    private final MenuItemElasticsearchRepository repository;
    private final ObjectMapper objectMapper;

    // Constructor injection - Spring will automatically inject dependencies
    // If ObjectMapper is configured as a bean, you can inject it too:
    // public MenuItemKafkaListener(MenuItemElasticsearchRepository repository, ObjectMapper objectMapper)
    public MenuItemKafkaListener(MenuItemElasticsearchRepository repository) {
        this.repository = repository;
        this.objectMapper = new ObjectMapper(); // Could also be injected if configured as a bean
    }

    @KafkaListener(topics = "menu-items", groupId = "menu-indexer-group")
    public void listen(String message) throws JsonProcessingException {
        MenuItemDocument item = objectMapper.readValue(message, MenuItemDocument.class);
        repository.save(item);
        System.out.println("Indexed to Elasticsearch: " + item.getName());
    }
}