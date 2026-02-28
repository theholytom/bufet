package cz.cvut.fel.nss.bufetcore.notificationservice.entities;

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
