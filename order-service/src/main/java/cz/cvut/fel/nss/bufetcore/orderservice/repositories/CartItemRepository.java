package cz.cvut.fel.nss.bufetcore.orderservice.repositories;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
}
