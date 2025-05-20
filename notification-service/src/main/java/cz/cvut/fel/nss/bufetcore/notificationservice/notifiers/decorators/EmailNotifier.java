package cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.decorators;

import cz.cvut.fel.nss.bufetcore.notificationservice.notifications.NotificationMessage;
import cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.Notifier;

public class EmailNotifier extends AbstractNotifierDecorator {

    public EmailNotifier(Notifier wrapped) {
        super(wrapped);
    }

    @Override
    public void send(NotificationMessage message) {
        super.send(message);
        sendEmail(message);
    }

    private void sendEmail(NotificationMessage message) {
        // TODO - email sending here,
    }
}
