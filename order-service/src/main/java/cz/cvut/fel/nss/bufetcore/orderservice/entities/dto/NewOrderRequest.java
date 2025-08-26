package cz.cvut.fel.nss.bufetcore.orderservice.entities.dto;

import java.util.List;

public record NewOrderRequest (List<String> orderContent) {
}
