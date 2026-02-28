package cz.cvut.fel.nss.bufetcore.menuservice.repository;

import cz.cvut.fel.nss.bufetcore.menuservice.model.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockItemRepository extends JpaRepository<StockItem, Integer> {
}
