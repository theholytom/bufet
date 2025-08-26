package cz.cvut.fel.nss.bufetcore.orderservice.entities.enums;

public enum PaymentStatus {
    UNPAID,           // No payment attempt yet
    PAID,             // Payment confirmed successfully
    FAILED,           // Payment attempt failed
    REFUNDED,         // Payment was refunded
    CANCELED          // Payment canceled before completion
}
