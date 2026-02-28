package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;


import java.math.BigDecimal;
import java.util.List;


public record CartDto(
        int id,
        List<CarItemDto> items,
        BigDecimal totalPrice
) {
}
