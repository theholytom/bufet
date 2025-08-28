package cz.cvut.fel.nss.bufetcore.orderservice.services.mappers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.Cart;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.CartDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class CartDtoMapper implements Function<Cart, CartDto> {

    @Autowired
    private CartItemDtoMapper cartItemDtoMapper;

    @Override
    public CartDto apply(Cart cart) {
        return new CartDto(cart.getId(), cart.getItems().stream().map(cartItemDtoMapper).collect(Collectors.toList()), cart.getTotalPrice());
    }
}
