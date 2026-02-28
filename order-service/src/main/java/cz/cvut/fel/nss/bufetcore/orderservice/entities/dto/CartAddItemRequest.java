package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

public record CartAddItemRequest(
        int cartId,
        int menuItemId,
        int quantityToAdd
) {
}
