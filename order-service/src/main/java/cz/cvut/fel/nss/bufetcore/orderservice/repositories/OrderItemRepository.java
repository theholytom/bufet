package cz.cvut.fel.nss.bufetcore.orderservice.repositories;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
}
