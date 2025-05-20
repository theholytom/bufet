package cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.decorators;

import cz.cvut.fel.nss.bufetcore.notificationservice.notifications.NotificationMessage;
import cz.cvut.fel.nss.bufetcore.notificationservice.notifiers.Notifier;


public abstract class AbstractNotifierDecorator implements Notifier {
    private final Notifier wrapped;

    public AbstractNotifierDecorator(Notifier wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void send(NotificationMessage message) {
        wrapped.send(message);
    }

    //TODO - logging here
}
