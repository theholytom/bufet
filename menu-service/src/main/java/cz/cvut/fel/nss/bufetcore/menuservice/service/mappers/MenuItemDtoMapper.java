package cz.cvut.fel.nss.bufetcore.menuservice.service.mappers;

import cz.cvut.fel.nss.bufetcore.menuservice.dto.MenuItemDto;
import cz.cvut.fel.nss.bufetcore.menuservice.model.MenuItem;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class MenuItemDtoMapper implements Function<MenuItem, MenuItemDto> {

    @Override
    public MenuItemDto apply(MenuItem menuItem) {
        MenuItemDto item = new MenuItemDto();
        item.setName(menuItem.getName());
        item.setDescription(menuItem.getDescription());
        item.setPrice(menuItem.getPrice());
        item.setCategory(menuItem.getCategory());
        item.setAvailable(menuItem.isAvailable());
        item.setImage(null);
        item.setStockItemIds(null);
        return item;
    }
}
