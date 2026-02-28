package cz.cvut.fel.nss.bufetcore.notificationservice.entities;

import java.math.BigDecimal;

public record OrderItemDto (
        int id,
        String name,
        int quantity,
        BigDecimal price
) {

    @Override
    public String toString() {
        return "\n| item name: " + name + " | quantity: " + quantity + "x | unit price: " + price + " |";
    }
}
