package cz.cvut.fel.nss.bufetcore.menuservice.repository;

import cz.cvut.fel.nss.bufetcore.menuservice.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {
}
