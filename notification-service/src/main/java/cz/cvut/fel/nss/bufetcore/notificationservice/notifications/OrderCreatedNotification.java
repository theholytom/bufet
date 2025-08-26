package cz.cvut.fel.nss.bufetcore.notificationservice.notifications;

import java.math.BigDecimal;

public class OrderCreatedNotification implements NotificationMessage {

    private final int id;
    private final BigDecimal total;
    private final String contents;

    public OrderCreatedNotification(int id, BigDecimal total, String contents) {
        this.id = id;
        this.total = total;
        this.contents = contents;
    }

    @Override
    public String format() {
        return "Objednávka číslo " + id + " byla vytvořena. Celková cena: " + total + " CZK, položky: " + contents;
    }
}
