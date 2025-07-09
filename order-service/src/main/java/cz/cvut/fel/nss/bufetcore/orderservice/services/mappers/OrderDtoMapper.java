package cz.cvut.fel.nss.bufetcore.orderservice.services.mappers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.Order;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.OrderDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.function.Function;

@Service
public class OrderDtoMapper implements Function<Order, OrderDto> {

    @Override
    public OrderDto apply(Order order) {
        return new OrderDto(new ArrayList<>(order.getItems()), order.getTotalPrice(), order.getStatus(), order.getDateCreated());
    }
}
