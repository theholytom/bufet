package cz.cvut.fel.nss.bufetcore.orderservice.services;

import cz.cvut.fel.nss.bufetcore.orderservice.entities.Cart;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.NewOrderRequest;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.dto.OrderDto;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.enums.OrderStatus;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.enums.PaymentStatus;
import cz.cvut.fel.nss.bufetcore.orderservice.repositories.CartItemRepository;
import cz.cvut.fel.nss.bufetcore.orderservice.repositories.CartRepository;
import cz.cvut.fel.nss.bufetcore.orderservice.repositories.OrderRepository;
import cz.cvut.fel.nss.bufetcore.orderservice.services.mappers.OrderDtoMapper;
import cz.cvut.fel.nss.bufetcore.orderservice.services.mappers.OrderItemMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import cz.cvut.fel.nss.bufetcore.orderservice.entities.Order;

@Service
public class OrderService {

    private KafkaTemplate<String, String> kafkaTemplate;
    private OrderRepository orderRepo;
    private OrderDtoMapper orderDtoMapper;
    private OrderItemMapper orderItemMapper;
    private CartService cartService;
    private CartItemRepository cartItemRepo;
    private CartRepository cartRepo;

    public String createOrder(NewOrderRequest newOrderRequest) {
        Order order = new Order();
        Cart cart = cartRepo.findById(0).get(); // TODO - choose from which cart should the items come

        order.setCustomerId(cart.getCustomerId()); // CUSTOMER ID from cart
        order.setItems(cart.getItems().stream()
                .map(orderItemMapper)
                .map(orderItem -> orderItem.setOrderAndReturn(order))
                .collect(Collectors.toList()));

        order.setTotalPrice(new BigDecimal(cart.getTotalPrice().toString()));
        order.setQuantity(order.getItems().size());
        order.setStatus(OrderStatus.CREATED);
        order.setDateCreated(new Date());

        // TODO - set dateScheduled - must be in the newOrderRequest

        order.setPaymentStatus(PaymentStatus.UNPAID);

        orderRepo.save(order);

        cartItemRepo.deleteAll(cart.getItems()); // chceme mazat cartItemy potom co vznikne objednávka?

        kafkaTemplate.send("order-created", "new order created, it contains: " + newOrderRequest.orderContent());
        return "order created and message sent via kafka";
    }

    public List<OrderDto> getAll() {
        return orderRepo.findAll().stream().map(orderDtoMapper).collect(Collectors.toList());
    }

    public OrderDto get(int id) {
        return orderRepo.findById(id).map(orderDtoMapper).get();
    }

    /**
     * Deletes an order by its ID.
     *
     * @param id the ID of the order to delete
     */
    public void delete(int id) {
        Order order = orderRepo.findById(id).get();
        orderRepo.delete(order);
        kafkaTemplate.send("order-deleted", "order deleted, it contained: " + order.getItems());
    }

    /**
     * Cancels an order by its ID if it is not older than 5 minutes.
     *
     * @param id the ID of the order to delete
     */
    public void cancel(int id) {
        Order order = orderRepo.findById(id).get();
        Date now = new Date();
        long fiveMinutesInMillis = 5 * 60 * 1000;
        if (now.getTime() - order.getDateCreated().getTime() <= fiveMinutesInMillis) {
            order.setStatus(OrderStatus.CANCELED);
            if (order.getPaymentStatus() == PaymentStatus.PAID) {
                order.setPaymentStatus(PaymentStatus.REFUNDED);
            } else {
                order.setPaymentStatus(PaymentStatus.CANCELED);
            }
            orderRepo.save(order);
            kafkaTemplate.send("order-canceled", "order canceled, it contained: " + order.getItems());
        } else {
            throw new ArithmeticException("Time limit to delete an order (5 mins) expired!");
        }
    }

    public void pickUp(int id) throws IllegalAccessException {
        Order order = orderRepo.findById(id).get();
        if (order.getPaymentStatus() != PaymentStatus.PAID) {
            throw new IllegalAccessException("This order has not been paid!");
        }
        order.setStatus(OrderStatus.COMPLETED);
        orderRepo.save(order);
    }
}
