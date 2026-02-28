package cz.cvut.fel.nss.bufetcore.notificationservice.notifications;

import cz.cvut.fel.nss.bufetcore.notificationservice.entities.OrderDto;

public class OrderCreatedNotification implements NotificationMessage {

    private OrderDto order;

    public OrderCreatedNotification(OrderDto order) {
        this.order = order;
    }

    @Override
    public String format() {
        return "The order with id: " + order.id() + " was created. Total price: " + order.totalPrice() + " EUR, items: " + order.items();
    }
}
