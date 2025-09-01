package cz.cvut.fel.nss.bufetcore.orderservice.services.mappers;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.OrderItem;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.OrderItemDto;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
public class OrderItemDtoMapper implements Function<OrderItem, OrderItemDto> {

    @Override
    public OrderItemDto apply(OrderItem item) {
        return new OrderItemDto(item.getId(), item.getName(), item.getQuantity(), item.getPrice());
    }
}
