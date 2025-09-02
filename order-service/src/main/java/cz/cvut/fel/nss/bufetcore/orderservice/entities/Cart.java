package cz.cvut.fel.nss.bufetcore.orderservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Cascade;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Cart {

    @Id
    @GeneratedValue
    private int id;

    private int customerId; // user-service

    @OneToMany(cascade = CascadeType.ALL)
    private Set<CartItem> items;

    private Date dateCreated;
    private BigDecimal totalPrice;

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public void addItem(CartItem item) {
        items.add(item);
        totalPrice = totalPrice.add(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
    }

    public void emptyCart() {
        items.clear();
    }
}
