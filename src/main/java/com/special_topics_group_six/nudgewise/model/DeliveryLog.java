package com.special_topics_group_six.nudgewise.model;

import java.time.LocalDateTime;

public class DeliveryLog {
    private int logId;
    private String invoiceId;
    private String recipientEmail;
    private String eventType;
    private String deliveryStatus;
    private LocalDateTime timestamp;

    public DeliveryLog() {
    }

    public DeliveryLog(String invoiceId, String recipientEmail, String eventType,
                       String deliveryStatus) {
        this(invoiceId, recipientEmail, eventType, deliveryStatus, LocalDateTime.now());
    }

    public DeliveryLog(String invoiceId, String recipientEmail, String eventType,
                       String deliveryStatus, LocalDateTime timestamp) {
        this.invoiceId = invoiceId;
        this.recipientEmail = recipientEmail;
        this.eventType = eventType;
        this.deliveryStatus = deliveryStatus;
        this.timestamp = timestamp;
    }

    public DeliveryLog(int logId, String invoiceId, String recipientEmail, String eventType,
                       String deliveryStatus, LocalDateTime timestamp) {
        this(invoiceId, recipientEmail, eventType, deliveryStatus, timestamp);
        this.logId = logId;
    }

    public DeliveryLog(int logId, String invoiceId, String recipientEmail, String eventType, String deliveryStatus) {
        this(logId, invoiceId, recipientEmail, eventType, deliveryStatus, LocalDateTime.now());
    }

    public int getLogId() { return logId; }
    public void setLogId(int logId) { this.logId = logId; }
    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }
    public String getRecipientEmail() { return recipientEmail; }
    public void setRecipientEmail(String recipientEmail) { this.recipientEmail = recipientEmail; }
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public String getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(String deliveryStatus) { this.deliveryStatus = deliveryStatus; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
