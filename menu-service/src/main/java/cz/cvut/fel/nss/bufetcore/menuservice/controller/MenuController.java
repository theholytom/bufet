package cz.cvut.fel.nss.bufetcore.menuservice.controller;

import cz.cvut.fel.nss.bufetcore.menuservice.dto.MenuItemDto;
import cz.cvut.fel.nss.bufetcore.menuservice.model.Menu;
import cz.cvut.fel.nss.bufetcore.menuservice.model.MenuItem;
import cz.cvut.fel.nss.bufetcore.menuservice.service.MenuService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController(value = "menu")
@RequestMapping("/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping
    public ResponseEntity<Menu> createMenu(@RequestBody Menu menu) {
        Menu created = menuService.createMenu(menu);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Menu> getMenu(@PathVariable Integer id) {
        return menuService.getMenu(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Menu> updateMenu(@PathVariable Integer id, @RequestBody Menu menu) {
        try {
            Menu updated = menuService.updateMenu(id, menu);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenu(@PathVariable Integer id) {
        menuService.deleteMenu(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{menuId}/items")
    public ResponseEntity<MenuItem> addMenuItem(@PathVariable Integer menuId, @RequestBody MenuItemDto menuItemDto) {
        try {
            MenuItem item = menuService.addMenuItemToMenu(menuId, menuItemDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(item);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Add a menu item by specifying just the stock item ID and available quantity
     *
     * @param menuId ID of the menu to add the item to
     * @param stockItemId ID of the stock item
     * @return created MenuItem
     */
    @PostMapping("/{menuId}/items/stock/{stockItemId}")
    public ResponseEntity<MenuItem> addMenuItemFromStock(
            @PathVariable Integer menuId,
            @PathVariable Integer stockItemId,
            @RequestParam(defaultValue = "0") Integer price) {
        try {
            MenuItem item = menuService.addMenuItemFromStock(menuId, stockItemId, price);
            return ResponseEntity.status(HttpStatus.CREATED).body(item);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }
}