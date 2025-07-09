package cz.cvut.fel.nss.bufetcore.orderservice.repositories;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {

}
