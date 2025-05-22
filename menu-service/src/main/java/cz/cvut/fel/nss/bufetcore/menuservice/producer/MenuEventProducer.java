package cz.cvut.fel.nss.bufetcore.menuservice.producer;

import cz.cvut.fel.nss.bufetcore.menuservice.event.MenuItemEvent;
import cz.cvut.fel.nss.bufetcore.menuservice.model.MenuItem;
import cz.cvut.fel.nss.bufetcore.menuservice.model.StockItem;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class MenuEventProducer {

    private final KafkaTemplate<String, MenuItemEvent> kafkaTemplate;

    public MenuEventProducer(KafkaTemplate<String, MenuItemEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishMenuItemCreated(MenuItem menuItem) {
        MenuItemEvent event = new MenuItemEvent();
        event.setId(menuItem.getId());
        event.setName(menuItem.getName());
        event.setDescription(menuItem.getDescription());
        event.setCategory(menuItem.getCategory());
        event.setAvailable(menuItem.isAvailable());
        event.setPrice(menuItem.getPrice());
        event.setStockItemIds(menuItem.getIngredients().stream()
                .map(StockItem::getId)
                .collect(Collectors.toList()));

        kafkaTemplate.send("menu-items", event);
    }
}

