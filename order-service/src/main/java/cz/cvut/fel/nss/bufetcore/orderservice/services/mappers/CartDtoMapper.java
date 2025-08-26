package cz.cvut.fel.nss.bufetcore.orderservice.services.mappers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.Cart;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.CartDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.function.Function;

@Service
public class CartDtoMapper implements Function<Cart, CartDto> {

    @Override
    public CartDto apply(Cart cart) {
        return new CartDto(new ArrayList<>(cart.getItems()), cart.getTotalPrice());
    }
}
