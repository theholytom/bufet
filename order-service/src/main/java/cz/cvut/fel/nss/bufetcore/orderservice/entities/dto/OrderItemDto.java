package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

import java.math.BigDecimal;

public record OrderItemDto (
        int id,
        String name,
        int quantity,
        BigDecimal price
) {
}
