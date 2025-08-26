package cz.cvut.fel.nss.bufetcore.orderservice.controllers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.CartAddItemRequest;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.CartUpdateRequest;
import cz.cvut.fel.nss.bufetcore.orderservice.services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // TODO - this method returns all carts by id, not only user specific
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getCart() {
        int idOfTheCart = 0; // TODO - we need to get the cart id from token - based on the user
        try {
            return ResponseEntity.ok().body(cartService.findById(idOfTheCart));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // remove item, change item quantity, empty cart
    @PatchMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateCart(@RequestBody CartUpdateRequest cartUpdateRequest) {
        cartService.update(cartUpdateRequest);
        return null;
    }

    // add item
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> addItemToCart(@RequestBody CartAddItemRequest cartAddItemRequest) {
        cartService.addItem(cartAddItemRequest);
        return null;
    }
}
