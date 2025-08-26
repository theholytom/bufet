package cz.cvut.fel.nss.bufetcore.orderservice.repositories;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
}
