package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;


import java.math.BigDecimal;

public record CarItemDto (
        int id,
        int menuItemId,
        String name,
        int quantity,
        BigDecimal price
) {
}
