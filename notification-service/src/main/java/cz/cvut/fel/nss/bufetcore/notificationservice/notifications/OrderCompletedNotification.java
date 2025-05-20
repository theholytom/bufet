package cz.cvut.fel.nss.bufetcore.notificationservice.notifications;

import java.math.BigDecimal;

public class OrderCompletedNotification implements NotificationMessage {

    private final int id;
    private final BigDecimal total;

    public OrderCompletedNotification(int id, BigDecimal total) {
        this.id = id;
        this.total = total;
    }

    @Override
    public String format() {
        return "Objednávka číslo " + id + " byla vytvořena. Celková cena: " + total + " CZK";
    }
}
