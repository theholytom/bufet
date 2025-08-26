package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

public record CartUpdateRequest(
        Integer cartItemToRemove,
        Integer cartItemToIncreaseQuantity,
        Integer cartItemToDecreaseQuantity,
        boolean emptyCart
) {
}
