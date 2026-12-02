package strategy;

import model.Notification;
import model.Recipient;

public class SmsGateway implements NotificationGateway {
    @Override
    public boolean canSend(Recipient recipient) {
        return recipient.getPhoneNumber() != null;      // SMS needs a phone number
    }

    // Fake send: a real system would call an SMS provider here
    @Override
    public void send(Notification notification) {
        if (Math.random() < 0.3) {                     // fake: provider fails 30% of the time
            throw new RuntimeException("SMS provider unavailable");
        }
        System.out.println("SMS sent to " + notification.getRecipient().getPhoneNumber()
                + ": " + notification.getMessage());
    }
}
