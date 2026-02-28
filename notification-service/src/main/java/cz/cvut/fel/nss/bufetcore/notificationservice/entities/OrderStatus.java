package cz.cvut.fel.nss.bufetcore.notificationservice.entities;

public enum OrderStatus {
    CREATED,           // Just created, not yet paid
    PROCESSING,        // Being prepared / packed
    READY_FOR_PICKUP,  // Waiting at counter / shelf
    COMPLETED,         // Successfully finished
    CANCELED,          // Canceled by user or system
}
