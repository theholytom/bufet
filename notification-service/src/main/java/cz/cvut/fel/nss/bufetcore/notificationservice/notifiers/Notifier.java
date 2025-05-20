package cz.cvut.fel.nss.bufetcore.notificationservice.notifiers;

import cz.cvut.fel.nss.bufetcore.notificationservice.notifications.NotificationMessage;

public interface Notifier {
    void send(NotificationMessage message);
}
