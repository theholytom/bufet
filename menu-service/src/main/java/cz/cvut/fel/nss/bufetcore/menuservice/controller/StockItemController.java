package cz.cvut.fel.nss.bufetcore.menuservice.controller;

import cz.cvut.fel.nss.bufetcore.menuservice.model.StockItem;
import cz.cvut.fel.nss.bufetcore.menuservice.service.StockItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stock-items")
public class StockItemController {

    private final StockItemService stockItemService;

    public StockItemController(StockItemService stockItemService) {
        this.stockItemService = stockItemService;
    }

    @PostMapping
    public ResponseEntity<StockItem> createStockItem(@RequestBody StockItem stockItem) {
        StockItem saved = stockItemService.createStockItem(stockItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<StockItem> getAllStockItems() {
        return stockItemService.getAllStockItems();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockItem> getStockItemById(@PathVariable Integer id) {
        return stockItemService.getStockItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockItem> updateStockItem(@PathVariable Integer id, @RequestBody StockItem updated) {
        try {
            StockItem result = stockItemService.updateStockItem(id, updated);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStockItem(@PathVariable Integer id) {
        stockItemService.deleteStockItem(id);
        return ResponseEntity.noContent().build();
    }
}
