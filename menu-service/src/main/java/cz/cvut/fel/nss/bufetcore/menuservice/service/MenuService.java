package cz.cvut.fel.nss.bufetcore.menuservice.service;

import cz.cvut.fel.nss.bufetcore.menuservice.dto.MenuItemDto;
import cz.cvut.fel.nss.bufetcore.menuservice.model.Menu;
import cz.cvut.fel.nss.bufetcore.menuservice.model.MenuItem;
import cz.cvut.fel.nss.bufetcore.menuservice.model.StockItem;
import cz.cvut.fel.nss.bufetcore.menuservice.producer.MenuEventProducer;
import cz.cvut.fel.nss.bufetcore.menuservice.repository.MenuItemRepository;
import cz.cvut.fel.nss.bufetcore.menuservice.repository.MenuRepository;
import cz.cvut.fel.nss.bufetcore.menuservice.repository.StockItemRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static java.lang.Thread.sleep;

@Service
public class MenuService {

    private final MenuRepository menuRepository;
    private final MenuItemRepository menuItemRepository;
    private final StockItemRepository stockItemRepository;
    private final MenuEventProducer menuEventProducer;

    public MenuService(MenuRepository menuRepository, MenuItemRepository menuItemRepository, StockItemRepository stockItemRepository, MenuEventProducer menuEventProducer) {
        this.menuRepository = menuRepository;
        this.menuItemRepository = menuItemRepository;
        this.stockItemRepository = stockItemRepository;
        this.menuEventProducer = menuEventProducer;
    }

    public Menu createMenu(Menu menu) {
//        menu.getActiveItems().stream().map(menuItemRepository::save);
        menu.getItems().forEach(menuItem -> menuItem.setMenu(menu));
        return menuRepository.save(menu);
    }

    @Cacheable(value = "MENU", key = "#id")
    public Optional<Menu> getMenu(Integer id) {
        try {
            Thread.sleep(3000); // 3000 ms = 3 seconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupted state
        }
        return menuRepository.findById(id);
    }

    @CachePut(value = "MENU", key = "#id")
    public Menu updateMenu(Integer id, Menu updatedMenu) {
        return menuRepository.findById(id)
                .map(menu -> {
                    menu.setName(updatedMenu.getName());
                    menu.setDescription(updatedMenu.getDescription());
                    menu.setActive(updatedMenu.isActive());
                    return menuRepository.save(menu);
                }).orElseThrow(() -> new RuntimeException("Menu not found"));
    }

    @CacheEvict(value = "MENU", key = "#id")
    public void deleteMenu(Integer id) {
        menuRepository.deleteById(id);
    }

    @CachePut(value = "MENU", key = "#menuId")
    public MenuItem addMenuItemToMenu(Integer menuId, MenuItemDto menuItemDto) {
        Menu menu = menuRepository.findById(menuId).orElseThrow(() -> new RuntimeException("Menu not found"));

        MenuItem menuItem = new MenuItem();
        menuItem.setName(menuItemDto.getName());
        menuItem.setDescription(menuItemDto.getDescription());
        menuItem.setPrice(menuItemDto.getPrice());
        menuItem.setCategory(menuItemDto.getCategory());
        menuItem.setAvailable(menuItemDto.isAvailable());
        menuItem.setImage(menuItemDto.getImage());

        List<StockItem> stockItems = stockItemRepository.findAllById(menuItemDto.getStockItemIds());
        menuItem.setIngredients(stockItems);

        menuItem.setMenu(menu);
        menu.getItems().add(menuItem);

        menuEventProducer.publishMenuItemCreated(menuItem);
        menuRepository.save(menu);
        return menuItem;
    }

    /**
     * Add a menu item by directly specifying a stock item ID and available quantity
     *
     * @param menuId ID of the menu to add the item to
     * @param stockItemId ID of the stock item to use as base for the menu item
     * @return created MenuItem
     * @throws RuntimeException if menu or stock item not found
     */
    @CachePut(value = "MENU", key = "#menuId")
    public MenuItem addMenuItemFromStock(Integer menuId, Integer stockItemId, Integer pricePerItem) {
        Menu menu = menuRepository.findById(menuId)
                .orElseThrow(() -> new RuntimeException("Menu not found with ID: " + menuId));
        
        StockItem stockItem = stockItemRepository.findById(stockItemId)
                .orElseThrow(() -> new RuntimeException("Stock item not found with ID: " + stockItemId));

        MenuItem menuItem = new MenuItem();
        menuItem.setName(stockItem.getName());
        menuItem.setPrice(pricePerItem);
        menuItem.setAvailable(stockItem.getQuantity() > 0);

        menuItem.setIngredients(Collections.singletonList(stockItem));

        menuItem.setMenu(menu);
        menu.getItems().add(menuItem);

        menuItem = menuItemRepository.save(menuItem);
        menuEventProducer.publishMenuItemCreated(menuItem);
        return menuItem;
    }
}