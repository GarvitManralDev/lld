package strategy;

import model.Notification;
import model.Recipient;

// Strategy: one implementation per channel; adding WhatsApp = one new class, no edits elsewhere
public interface NotificationGateway {
    boolean canSend(Recipient recipient);       // does the recipient have the contact this channel needs?
    void send(Notification notification);
}
