package cz.cvut.fel.nss.bufetcore.menuservice.repository;

import cz.cvut.fel.nss.bufetcore.menuservice.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menu, Integer> {
}
