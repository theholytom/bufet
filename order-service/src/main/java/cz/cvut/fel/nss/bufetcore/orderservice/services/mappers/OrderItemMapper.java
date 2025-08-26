package cz.cvut.fel.nss.bufetcore.orderservice.services.mappers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.CartItem;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.OrderItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.function.Function;

@Service
public class OrderItemMapper implements Function<CartItem, OrderItem> {

    @Override
    public OrderItem apply(CartItem cartItem) {
        OrderItem item = new OrderItem();
        item.setMenuItemId(cartItem.getMenuItemId());
        item.setQuantity(cartItem.getQuantity());
        item.setName(cartItem.getName());
        item.setPrice(new BigDecimal(cartItem.getPrice().toString()));
        return item;
    }
}
