package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.CartItem;

import java.math.BigDecimal;
import java.util.List;

public record CartDto(
        List<CartItem> items,
        BigDecimal totalPrice
) {
}
