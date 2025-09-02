package cz.cvut.fel.nss.bufetcore.orderservice.entities;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.enums.OrderStatus;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders") // order is reserved keyword in SQL
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue
    private int id;

    private int customerId; // user-service

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    private int quantity;
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Date dateCreated;
    private Date dateScheduled;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

}
