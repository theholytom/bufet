package cz.cvut.fel.nss.bufetcore.orderservice.services;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.Cart;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.CartItem;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.CartAddItemRequest;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.CartDto;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.CartUpdateRequest;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.MenuItemDto;
import cz.cvut.fel.nss.bufetcore.orderservice.repositories.CartItemRepository;
import cz.cvut.fel.nss.bufetcore.orderservice.repositories.CartRepository;
import cz.cvut.fel.nss.bufetcore.orderservice.services.mappers.CartDtoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.util.Set;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;
    @Autowired
    private CartDtoMapper cartDtoMapper;
    @Autowired
    private WebClient.Builder webClientBuilder;
    @Autowired
    private CartItemRepository cartItemRepo;

    public CartDto findById(int id) {
        return cartRepo.findById(id).map(cartDtoMapper).get();
    }

    public CartDto createCart(Cart cart) {
        return cartDtoMapper.apply(cartRepo.save(cart));
    }

    public void update(CartUpdateRequest request) {
        //najít košík - podle userId pokud každý user má jenom jeden, nebo podle id košíku - bud z requestu nebo nevim jak
        Cart cart = new Cart();

        if (request.cartItemToRemove() != null) {
            CartItem toRemove = cart.getItems().stream()
                    .filter(item -> item.getId() == request.cartItemToRemove())
                    .findFirst()
                    .orElse(null);
            assert toRemove != null;
            cart.removeItem(toRemove);
            cartItemRepo.delete(toRemove);
        }

        if (request.cartItemToIncreaseQuantity() != null) {
            CartItem toIncrement = cart.getItems().stream()
                    .filter(item -> item.getId() == request.cartItemToIncreaseQuantity())
                    .findFirst()
                    .orElse(null);
            assert toIncrement != null;
            toIncrement.increaseQuantity();
        }

        if (request.cartItemToDecreaseQuantity() != null) {
            CartItem toDecrement = cart.getItems().stream()
                    .filter(item -> item.getId() == request.cartItemToDecreaseQuantity())
                    .findFirst()
                    .orElse(null);
            assert toDecrement != null;
            toDecrement.decreaseQuantity();
            if (toDecrement.getQuantity() <= 0) {
                cart.removeItem(toDecrement);
                cartItemRepo.delete(toDecrement);
            }
        }

        if (request.emptyCart() == true) {
            Set<CartItem> items = cart.getItems();
            cart.emptyCart();
            cartItemRepo.deleteAll(items);
        }

        cartRepo.save(cart);
        // když vysypu košík tak smažu cart itemy z db?
        // obecně kdy mazat (jestli vůbec) cart itemy - odebrání x snížení počtu na 0
    }

    // tady dostanu menuItem id a počet kusů, udělám request na menuservice a vytvořím z toho cartItem
    // TODO - the cart id comes from request - to be replaced
    public void addItem(CartAddItemRequest request) {
        Cart cart = cartRepo.findById(request.cartId()).get();

        MenuItemDto menuItem = webClientBuilder.build()
                .get()
                .uri("http://menu-service/menu-items/" + request.menuItemId())
                .retrieve()
                .bodyToMono(MenuItemDto.class)
                .block();
        assert menuItem != null;

        CartItem item = new CartItem();
        item.setMenuItemId(request.menuItemId());
        item.setName(menuItem.name());
        item.setQuantity(request.quantityToAdd());
        item.setPrice(BigDecimal.valueOf(menuItem.price()));
        item.setCart(cart);

        cart.addItem(item);

        cartRepo.save(cart);

    }
}
