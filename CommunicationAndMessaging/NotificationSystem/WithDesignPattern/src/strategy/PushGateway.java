package strategy;

import model.Notification;
import model.Recipient;

public class PushGateway implements NotificationGateway {
    @Override
    public boolean canSend(Recipient recipient) {
        return recipient.getPushToken() != null;        // PUSH needs a push token
    }

    // Fake send: a real system would call FCM / APNs with the token + message
    @Override
    public void send(Notification notification) {
        if (Math.random() < 0.3) {                     // fake: provider fails 30% of the time
            throw new RuntimeException("PUSH provider unavailable");
        }
        System.out.println("PUSH sent to " + notification.getRecipient().getPushToken()
                + ": " + notification.getMessage());
    }
}
