package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

import java.math.BigDecimal;

public record MenuItemDto(
        String name,
        BigDecimal price,
        String category
) {

}
