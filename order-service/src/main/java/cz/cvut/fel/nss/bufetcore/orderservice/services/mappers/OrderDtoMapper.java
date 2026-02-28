package cz.cvut.fel.nss.bufetcore.orderservice.services.mappers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.Order;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.OrderDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OrderDtoMapper implements Function<Order, OrderDto> {

    @Autowired
    private OrderItemDtoMapper orderItemDtoMapper;

    @Override
    public OrderDto apply(Order order) {
        return new OrderDto(order.getId(), order.getItems().stream().map(orderItemDtoMapper).collect(Collectors.toList()), order.getTotalPrice(), order.getStatus(), order.getDateCreated());
    }
}
