package cz.cvut.fel.nss.bufetcore.notificationservice.notifiers;

import cz.cvut.fel.nss.bufetcore.notificationservice.notifications.NotificationMessage;

/** Serves as the end of decorator chain **/
public class DefaultNotifier implements Notifier {

    @Override
    public void send(NotificationMessage message) {
        // null object pattern
    }
}
