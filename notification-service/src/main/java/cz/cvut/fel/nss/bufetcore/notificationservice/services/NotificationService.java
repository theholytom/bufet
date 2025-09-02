package cz.cvut.fel.nss.bufetcore.notificationservice.services;

import cz.cvut.fel.nss.bufetcore.notificationservice.entities.OrderDto;
import cz.cvut.fel.nss.bufetcore.notificationservice.notifications.NotificationMessage;
import cz.cvut.fel.nss.bufetcore.notificationservice.notifications.OrderCreatedNotification;
import cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.DefaultNotifier;
import cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.Notifier;
import cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.decorators.EmailNotifier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class NotificationService {

    @Autowired
    private JavaMailSender mailSender;

    // TODO - handle notification message from listeners and send notification with help of decorators

    public void OrderCreated(OrderDto data) {
        NotificationMessage message = new OrderCreatedNotification(data);

        Notifier notifier = new EmailNotifier(new DefaultNotifier(), mailSender);
        notifier.send(message);
    }


    // EXAMPLE
//    Notifier notifier = new EmailNotifier(
//            new SMSNotifier(
//                    new BaseNotifier()), mailSender);
//    NotificationMessage order = new OrderCompletedNotification("X123", 199.90);
//        notifier.send(order);
}
