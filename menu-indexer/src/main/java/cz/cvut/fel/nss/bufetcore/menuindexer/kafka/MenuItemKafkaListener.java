package cz.cvut.fel.nss.bufetcore.menuindexer.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import cz.cvut.fel.nss.bufetcore.menuindexer.elastic.MenuItemElasticsearchRepository;
import cz.cvut.fel.nss.bufetcore.menuindexer.model.MenuItemDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MenuItemKafkaListener {

    @Autowired
    private MenuItemElasticsearchRepository repository;

    @KafkaListener(topics = "menu-items", groupId = "menu-indexer-group")
    public void listen(String message) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        MenuItemDocument item = mapper.readValue(message, MenuItemDocument.class);
        repository.save(item);
        System.out.println("Indexed to Elasticsearch: " + item.getName());
    }
}

