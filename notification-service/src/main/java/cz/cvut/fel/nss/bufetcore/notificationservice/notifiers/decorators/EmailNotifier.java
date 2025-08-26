package cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.decorators;

import cz.cvut.fel.nss.bufetcore.notificationservice.notifications.NotificationMessage;
import cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.Notifier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;


public class EmailNotifier extends AbstractNotifierDecorator {

    private JavaMailSender mailSender;

    public EmailNotifier(Notifier wrapped, JavaMailSender mailSender) {
        super(wrapped);
        this.mailSender = mailSender;
    }

    @Override
    public void send(NotificationMessage message) {
        super.send(message);
        sendEmail(message);
    }

    private void sendEmail(NotificationMessage message) {
        // TODO - email sending here,

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setFrom("example@example.com"); // sender email address
        mail.setTo("test@example.com"); // recipient email address
        mail.setText(message.format()); // email content
        mail.setSubject("subject"); // mail subject

        mailSender.send(mail);
    }
}
