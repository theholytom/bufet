package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

public record CartUpdateRequest(
        int cartItemToRemove,
        int cartItemToIncreaseQuantity,
        int cartItemToDecreaseQuantity,
        boolean emptyCart
) {
}
