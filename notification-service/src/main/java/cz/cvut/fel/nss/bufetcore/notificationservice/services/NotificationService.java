package cz.cvut.fel.nss.bufetcore.notificationservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Autowired
    private JavaMailSender mailSender;

    // TODO - handle notification message from listeners and send notification with help of decorators


    // EXAMPLE
//    Notifier notifier = new EmailNotifier(
//            new SMSNotifier(
//                    new BaseNotifier()), mailSender);
//    NotificationMessage order = new OrderCompletedNotification("X123", 199.90);
//        notifier.send(order);
}
