package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

import java.math.BigDecimal;
import java.util.List;

public record MenuItemDto(
        String name,
        String description,
        double price,
        String category,
        boolean available,
        String image,
        List<Integer>stockItemIds
) {

}
