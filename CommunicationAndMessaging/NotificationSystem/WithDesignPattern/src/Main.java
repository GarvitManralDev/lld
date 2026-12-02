import enums.NotificationType;
import model.Notification;
import model.Recipient;
import service.NotificationService;

void main() {
    NotificationService service = new NotificationService(3);     // 3 sender threads

    Recipient garvit = new Recipient("u1", "garvit@mail.com", "+91-9876543210", "device-token-123");
    Recipient rahul = new Recipient("u2", "rahul@mail.com", null, null);       // email only

    // Scenario 1: one per channel, sent in parallel; failures are retried
    System.out.println("========== SCENARIO 1: Send on every channel ==========");
    service.sendNotification(new Notification.Builder(garvit, NotificationType.EMAIL, "Your order #42 is on the way")
            .addSubject("Order shipped")
            .build());
    service.sendNotification(new Notification.Builder(garvit, NotificationType.SMS, "Your OTP is 4821").build());   // no subject needed
    service.sendNotification(new Notification.Builder(garvit, NotificationType.PUSH, "Rahul sent you a friend request").build());
    service.sendNotification(new Notification.Builder(rahul, NotificationType.EMAIL, "We got your payment of Rs 499")
            .addSubject("Payment received")
            .build());
    System.out.println("[main] all 4 handed off, main thread is not blocked");

    // Scenario 2: bad input fails fast, before anything is queued
    System.out.println("\n========== SCENARIO 2: Error cases ==========");
    try {
        service.sendNotification(new Notification.Builder(rahul, NotificationType.SMS, "Hi").build());   // rahul has no phone
    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
    }
    try {
        new Notification.Builder(garvit, NotificationType.EMAIL, "   ").build();                       // blank message
    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
    }

    System.out.println();
    service.shutdown();                                                         // waits for queued sends
    System.out.println("[main] done");
}
