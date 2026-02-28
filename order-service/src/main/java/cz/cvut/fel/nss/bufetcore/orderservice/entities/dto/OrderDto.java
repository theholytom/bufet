package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public record OrderDto(
        int id,
        List<OrderItemDto> items,
        BigDecimal totalPrice,
        OrderStatus status,
        Date dateCreated
) {
}
