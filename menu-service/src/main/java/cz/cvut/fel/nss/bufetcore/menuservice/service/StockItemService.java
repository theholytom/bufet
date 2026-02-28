package cz.cvut.fel.nss.bufetcore.menuservice.service;

import cz.cvut.fel.nss.bufetcore.menuservice.model.StockItem;
import cz.cvut.fel.nss.bufetcore.menuservice.repository.StockItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockItemService {

    private final StockItemRepository stockItemRepository;

    public StockItemService(StockItemRepository stockItemRepository) {
        this.stockItemRepository = stockItemRepository;
    }

    public StockItem createStockItem(StockItem item) {
        return stockItemRepository.save(item);
    }

    public List<StockItem> getAllStockItems() {
        return stockItemRepository.findAll();
    }

    public Optional<StockItem> getStockItemById(Integer id) {
        return stockItemRepository.findById(id);
    }

    public StockItem updateStockItem(Integer id, StockItem updated) {
        return stockItemRepository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setQuantity(updated.getQuantity());
                    existing.setUnit(updated.getUnit());
                    existing.setReorderLevel(updated.getReorderLevel());
                    return stockItemRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("StockItem not found"));
    }

    public void deleteStockItem(Integer id) {
        stockItemRepository.deleteById(id);
    }
}
