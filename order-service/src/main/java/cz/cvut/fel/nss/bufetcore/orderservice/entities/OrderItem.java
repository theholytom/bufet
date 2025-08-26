package cz.cvut.fel.nss.bufetcore.orderservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderItem {

    @Id
    @GeneratedValue
    private int id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
    private int menuItemId;
    private String name;
    private int quantity;
    private BigDecimal price;

    public OrderItem setOrderAndReturn(Order order) {
        this.setOrder(order);
        return this;
    }
}
