package strategy;

import model.Notification;
import model.Recipient;

public class EmailGateway implements NotificationGateway {
    @Override
    public boolean canSend(Recipient recipient) {
        return recipient.getEmail() != null;            // email needs an email address
    }

    // Fake send: a real system would call an email provider here
    @Override
    public void send(Notification notification) {
        if (Math.random() < 0.3) {                     // fake: provider fails 30% of the time
            throw new RuntimeException("EMAIL provider unavailable");
        }
        System.out.println("EMAIL sent to " + notification.getRecipient().getEmail()
                + " | " + notification.getSubject() + ": " + notification.getMessage());
    }
}
