package cz.cvut.fel.nss.bufetcore.orderservice.services.mappers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.CartItem;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.CarItemDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.function.Function;

@Service
public class CartItemDtoMapper implements Function<CartItem, CarItemDto> {

    @Override
    public CarItemDto apply(CartItem cartItem) {
        return new CarItemDto(cartItem.getId(), cartItem.getMenuItemId(), cartItem.getName(), cartItem.getQuantity(), new BigDecimal(String.valueOf(cartItem.getPrice())));
    }
}
