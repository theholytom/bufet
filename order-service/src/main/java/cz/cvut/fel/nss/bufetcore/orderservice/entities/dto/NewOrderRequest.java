package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

import java.util.List;

// List<String> only for testing purposes
public record NewOrderRequest (List<String> orderContent) {
}
